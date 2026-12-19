package com.mllmm.opensource.api.ratelimit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.util.concurrent.RateLimiter;
import com.mllmm.opensource.api.utils.ClientIpUtils;
import com.mllmm.opensource.api.utils.Result;
import com.mllmm.opensource.api.utils.crypto.NoEncrypt;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 对外接口限流拦截器
 *
 * @author mango
 * {@code @date} 2026/10/13
 */
@Slf4j
public class RateLimitInterceptor implements HandlerInterceptor {

    /**
     * 请求属性：已获取的全局分组信号量（afterCompletion 释放用）
     */
    private static final String ATTR_SEMAPHORE = "RATE_LIMIT_SEMAPHORE";

    /**
     * 请求属性：已计入的 IP 在途计数（afterCompletion 释放用）
     */
    private static final String ATTR_IP_COUNTER = "RATE_LIMIT_IP_COUNTER";

    @Resource
    private RateLimitProperties properties;

    /**
     * 分组全局并发信号量（key 为分组枚举名）
     */
    private final Map<String, Semaphore> groupSemaphores = new ConcurrentHashMap<>();

    /**
     * 每 IP 令牌桶缓存：key = ip，10 分钟不活跃自动淘汰，LRU 上限防伪造海量 IP
     */
    private Cache<String, RateLimiter> ipRateLimiters;

    /**
     * 每 IP 在途计数缓存：key = ip，10 分钟不活跃自动淘汰
     */
    private Cache<String, AtomicInteger> ipInFlightCounters;

    /**
     * 明文响应序列化（与 CryptoResAdvice 保持同一套写法）
     */
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 依据配置初始化信号量与缓存
     */
    @PostConstruct
    public void init() {
        groupSemaphores.put(RateLimitType.AI_PARSE.name(), new Semaphore(properties.getAiParsePermits()));
        groupSemaphores.put(RateLimitType.FREE_PARSE.name(), new Semaphore(properties.getFreeParsePermits()));
        groupSemaphores.put(RateLimitType.PLATE.name(), new Semaphore(properties.getPlatePermits()));
        groupSemaphores.put(RateLimitType.PSA.name(), new Semaphore(properties.getPsaPermits()));
        groupSemaphores.put(RateLimitType.CALLBACK.name(), new Semaphore(properties.getCallbackPermits()));
        groupSemaphores.put(RateLimitType.DEFAULT.name(), new Semaphore(properties.getDefaultPermits()));

        /* 令牌桶缓存：LRU 上限防止攻击者伪造海量 IP 撑爆限流器本身 */
        ipRateLimiters = CacheBuilder.newBuilder()
                .maximumSize(properties.getIpCacheMaxSize())
                .expireAfterAccess(10, TimeUnit.MINUTES)
                .build();

        ipInFlightCounters = CacheBuilder.newBuilder()
                .maximumSize(properties.getIpCacheMaxSize())
                .expireAfterAccess(10, TimeUnit.MINUTES)
                .build();
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        if (!properties.isEnabled()) {
            return true;
        }

        String uri = request.getRequestURI();
        String ip = ClientIpUtils.get(request);

        /* ---- 第一层：请求体大小校验（Content-Length 为 -1 表示分块传输，交给容器兜底） ---- */
        long contentLength = request.getContentLengthLong();
        if (contentLength > properties.getMaxBodyBytes()) {
            log.warn("[限流] 请求体超限拦截 ip={} uri={} contentLength={}", ip, uri, contentLength);
            return reject(request, response, handler, "请求体过大，请稍后再试");
        }

        RateLimitType type = RateLimitType.resolve(uri);

        /* ---- 第二层：每 IP QPS 限频（令牌桶瞬时判定，不排队，攻击流量快速失败） ----
         * 支付回调来源为平台服务器，不做 IP 限频，避免误杀 */
        if (type != RateLimitType.CALLBACK) {
            RateLimiter limiter = ipRateLimiters.asMap()
                    .computeIfAbsent(ip, key -> RateLimiter.create(properties.getPerIpQps()));
            if (!limiter.tryAcquire()) {
                log.warn("[限流] IP 频率超限拦截 ip={} uri={}", ip, uri);
                return reject(request, response, handler, "请求过于频繁，请稍后再试");
            }
        }

        /* ---- 第三层：分组全局并发上限（超量立即拒绝，防止慢请求堆积导致线程/内存耗尽） ---- */
        Semaphore semaphore = groupSemaphores.get(type.name());
        if (semaphore != null && !semaphore.tryAcquire()) {
            log.warn("[限流] 全局并发超限拦截 ip={} uri={} group={}", ip, uri, type);
            return reject(request, response, handler, "当前排队人数较多，请稍后再试");
        }

        /* ---- 第四层：每 IP 在途并发上限；失败需回退第三层已占用的信号量 ---- */
        if (type != RateLimitType.CALLBACK) {
            AtomicInteger counter = ipInFlightCounters.asMap().computeIfAbsent(ip, key -> new AtomicInteger());
            if (counter.incrementAndGet() > properties.getPerIpMaxInFlight()) {
                counter.decrementAndGet();
                if (semaphore != null) {
                    semaphore.release();
                }
                log.warn("[限流] IP 在途并发超限拦截 ip={} uri={}", ip, uri);
                return reject(request, response, handler, "请求过于频繁，请稍后再试");
            }
            request.setAttribute(ATTR_IP_COUNTER, counter);
        }

        /* 标记信号量，afterCompletion 统一释放 */
        request.setAttribute(ATTR_SEMAPHORE, semaphore);
        return true;
    }

    /**
     * 拒绝请求并保持响应形态与接口契约一致
     */
    private boolean reject(HttpServletRequest request, HttpServletResponse response, Object handler, String message)
            throws IOException {
        if (!isPlainText(handler)) {
            throw new RateLimitException(message);
        }
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(objectMapper.writeValueAsString(Result.fail(message)));
        return false;
    }

    /**
     * 判断目标处理器是否为明文响应入口（标了 {@link NoEncrypt} 的类或方法）
     *
     * @param handler 目标处理器
     * @return true 表示响应为明文
     */
    private boolean isPlainText(Object handler) {
        if (!(handler instanceof HandlerMethod)) {
            return false;
        }
        HandlerMethod handlerMethod = (HandlerMethod) handler;
        return handlerMethod.hasMethodAnnotation(NoEncrypt.class)
                || handlerMethod.getBeanType().isAnnotationPresent(NoEncrypt.class);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        release(request);
    }

    /**
     * 释放该请求占用的全局信号量与 IP 在途计数（存在才释放，幂等）
     *
     * @param request 当前请求
     */
    private void release(HttpServletRequest request) {
        Object counter = request.getAttribute(ATTR_IP_COUNTER);
        if (counter instanceof AtomicInteger) {
            ((AtomicInteger) counter).decrementAndGet();
            request.removeAttribute(ATTR_IP_COUNTER);
        }
        Object semaphore = request.getAttribute(ATTR_SEMAPHORE);
        if (semaphore instanceof Semaphore) {
            ((Semaphore) semaphore).release();
            request.removeAttribute(ATTR_SEMAPHORE);
        }
    }
}
