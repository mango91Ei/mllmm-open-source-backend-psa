package com.mllmm.opensource.api.ratelimit;

/**
 * 接口分组枚举（限流维度）
 * <p>
 * 按单次请求的耗时与内存占用将对外接口分为多档，分别施加不同强度的全局并发上限。
 *
 * @author mango
 * {@code @date} 2026/10/13
 */
public enum RateLimitType {

    /**
     * AI 解析类：api/ai/chat/**
     */
    AI_PARSE,

    /**
     * 免费解盘类：api/qm/free/**
     */
    FREE_PARSE,

    /**
     * 排盘计算类：api/qm/**、api/yb/**
     */
    PLATE,

    /**
     * 紫微斗数类：api/psa/**
     */
    PSA,

    /**
     * 回调类：api/alipay/**、api/wechatPay/**
     */
    CALLBACK,

    /**
     * 其他 api/** 接口兜底分组
     */
    DEFAULT;

    /**
     * 按 URI 解析接口分组
     *
     * @param uri 请求路径（如 /api/qm/arrangeQm）
     * @return 分组，uri 为空时归 DEFAULT
     */
    public static RateLimitType resolve(String uri) {
        if (uri == null || uri.isEmpty()) {
            return DEFAULT;
        }
        if (uri.startsWith("/api/ai/chat/")) {
            return AI_PARSE;
        }
        /* 免费解盘须先于 PLATE 判定：/api/qm/free/** 亦以 /api/qm/ 开头 */
        if (uri.startsWith("/api/qm/free/")) {
            return FREE_PARSE;
        }
        if (uri.startsWith("/api/qm/") || uri.startsWith("/api/yb/")) {
            return PLATE;
        }
        /* 紫微斗数（api/psa/**）独立分组 */
        if (uri.startsWith("/api/psa/")) {
            return PSA;
        }
        if (uri.startsWith("/api/alipay/") || uri.startsWith("/api/wechatPay/")) {
            return CALLBACK;
        }
        return DEFAULT;
    }
}
