package com.mllmm.opensource.api.utils;

import org.apache.commons.lang3.StringUtils;

import javax.servlet.http.HttpServletRequest;

/**
 * 客户端 IP 解析
 * @author mango
 * {@code @date} 2026/10/27
 */
public final class ClientIpUtils {

    /**
     * 代理链路头（形如「客户端, 代理一, 代理二」）
     */
    private static final String HEADER_FORWARDED_FOR = "X-Forwarded-For";

    /**
     * 代理改写头（单值）
     */
    private static final String HEADER_REAL_IP = "X-Real-IP";

    /**
     * 代理未提供地址时的占位值，语义等价于「没取到」
     */
    private static final String UNKNOWN = "unknown";

    private ClientIpUtils() {
    }

    /**
     * 解析客户端 IP
     *
     * @param request 当前请求
     * @return 客户端 IP；代理头均无有效值时回退直连地址（本机调用为 127.0.0.1）
     */
    public static String get(HttpServletRequest request) {

        String forwarded = request.getHeader(HEADER_FORWARDED_FOR);

        if (usable(forwarded)) {

            int comma = forwarded.indexOf(',');

            return (comma > 0 ? forwarded.substring(0, comma) : forwarded).trim();
        }

        String realIp = request.getHeader(HEADER_REAL_IP);

        return usable(realIp) ? realIp.trim() : request.getRemoteAddr();
    }

    /**
     * 表头值是否可用（非空白且非 unknown 占位）
     */
    private static boolean usable(String header) {

        return StringUtils.isNotBlank(header) && !UNKNOWN.equalsIgnoreCase(header.trim());
    }
}
