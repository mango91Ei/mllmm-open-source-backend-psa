package com.mllmm.opensource.api.error.request;

/**
 * 请求参数为空异常统一处理
 *
 * @author mango
 * {@code @date} 2024/11/20 8:23
 */
public class RequestParamsNullException extends IllegalArgumentException {

    private static final long serialVersionUID = 1L;

    public RequestParamsNullException(String message) {
        super(message);
    }

}
