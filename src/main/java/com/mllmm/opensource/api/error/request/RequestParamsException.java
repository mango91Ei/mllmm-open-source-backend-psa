package com.mllmm.opensource.api.error.request;

/**
 * 请求参数异常统一处理
 *
 * @author mango
 * {@code @date} 2024/11/20 8:23
 */
public class RequestParamsException extends IllegalArgumentException {

    private static final long serialVersionUID = 1L;

    public RequestParamsException(String message) {
        super(message);
    }

}
