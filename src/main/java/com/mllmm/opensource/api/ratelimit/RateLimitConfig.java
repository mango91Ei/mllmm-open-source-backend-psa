package com.mllmm.opensource.api.ratelimit;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 限流拦截器注册
 *
 * @author mango
 * {@code @date} 2026/10/13
 */
@Configuration
public class RateLimitConfig implements WebMvcConfigurer {

    /**
     * 对外接口统一前缀
     */
    private static final String API_PATTERN = "/api/**";

    /**
     * 限流拦截器（独立 Bean，便于注入配置项）
     *
     * @return 限流拦截器
     */
    @Bean
    public RateLimitInterceptor rateLimitInterceptor() {
        return new RateLimitInterceptor();
    }

    /**
     * 注册限流拦截器：拦截全部对外接口；/error 为容器错误转发路径，不重复限流
     *
     * @param registry 拦截器注册表
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(rateLimitInterceptor())
                .addPathPatterns(API_PATTERN)
                .excludePathPatterns("/error");
    }
}
