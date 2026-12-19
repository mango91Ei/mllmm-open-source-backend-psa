package com.mllmm.opensource.api.ratelimit;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 限流配置项（application.yml 中 ratelimit.* 前缀，均有兜底默认值）
 *
 * @author mango
 * {@code @date} 2026/10/13
 */
@Component
@ConfigurationProperties(prefix = "ratelimit")
public class RateLimitProperties {

    /**
     * 是否启用限流（灰度/压测时可关闭）
     */
    private boolean enabled = true;

    /**
     * 每 IP 限频：每秒放行请求数（超出立即拒绝，不排队）
     */
    private double perIpQps = 20.0;

    /**
     * 每 IP 同时在途请求数上限
     */
    private int perIpMaxInFlight = 6;

    /**
     * 请求体大小上限（字节）
     */
    private long maxBodyBytes = 512 * 1024;

    /**
     * AI 解析类接口全局并发上限
     */
    private int aiParsePermits = 8;

    /**
     * 免费解盘类接口全局并发上限
     */
    private int freeParsePermits = 128;

    /**
     * 排盘计算类接口全局并发上限
     */
    private int platePermits = 48;

    /**
     * 紫微斗数类接口（api/psa/**）全局并发上限
     */
    private int psaPermits = 32;

    /**
     * 回调类接口全局并发上限
     */
    private int callbackPermits = 32;

    /**
     * 其他接口全局并发上限
     */
    private int defaultPermits = 64;

    /**
     * IP 桶缓存最大条目数（防伪造海量 IP 撑爆限流器内存，超出按 LRU 淘汰）
     */
    private long ipCacheMaxSize = 50000;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public double getPerIpQps() {
        return perIpQps;
    }

    public void setPerIpQps(double perIpQps) {
        this.perIpQps = perIpQps;
    }

    public int getPerIpMaxInFlight() {
        return perIpMaxInFlight;
    }

    public void setPerIpMaxInFlight(int perIpMaxInFlight) {
        this.perIpMaxInFlight = perIpMaxInFlight;
    }

    public long getMaxBodyBytes() {
        return maxBodyBytes;
    }

    public void setMaxBodyBytes(long maxBodyBytes) {
        this.maxBodyBytes = maxBodyBytes;
    }

    public int getAiParsePermits() {
        return aiParsePermits;
    }

    public void setAiParsePermits(int aiParsePermits) {
        this.aiParsePermits = aiParsePermits;
    }

    public int getFreeParsePermits() {
        return freeParsePermits;
    }

    public void setFreeParsePermits(int freeParsePermits) {
        this.freeParsePermits = freeParsePermits;
    }

    public int getPlatePermits() {
        return platePermits;
    }

    public void setPlatePermits(int platePermits) {
        this.platePermits = platePermits;
    }

    public int getPsaPermits() {
        return psaPermits;
    }

    public void setPsaPermits(int psaPermits) {
        this.psaPermits = psaPermits;
    }

    public int getCallbackPermits() {
        return callbackPermits;
    }

    public void setCallbackPermits(int callbackPermits) {
        this.callbackPermits = callbackPermits;
    }

    public int getDefaultPermits() {
        return defaultPermits;
    }

    public void setDefaultPermits(int defaultPermits) {
        this.defaultPermits = defaultPermits;
    }

    public long getIpCacheMaxSize() {
        return ipCacheMaxSize;
    }

    public void setIpCacheMaxSize(long ipCacheMaxSize) {
        this.ipCacheMaxSize = ipCacheMaxSize;
    }
}
