package com.mllmm.opensource.api.ratelimit;

/**
 * 限流拒绝异常
 *
 * @author mango
 * {@code @date} 2026/10/13
 */
public class RateLimitException extends RuntimeException {

    public RateLimitException(String message) {
        super(message);
    }
}
