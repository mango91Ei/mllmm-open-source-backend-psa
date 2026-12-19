package com.mllmm.opensource.api.error;

import com.mllmm.opensource.api.error.request.RequestParamsException;
import com.mllmm.opensource.api.error.request.RequestParamsNullException;
import com.mllmm.opensource.api.ratelimit.RateLimitException;
import com.mllmm.opensource.api.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;

/**
 * 全局异常处理
 *
 * @author mango
 * @date 2024/11/19
 */

@Slf4j
@RestControllerAdvice
public class GlobalException {

    /**
     * Get请求参数为空异常统一处理
     */
    @ExceptionHandler(value = RequestParamsNullException.class)
    public Result<Object> requestParamsNullException(RequestParamsNullException e) {
        log.error(e.getMessage(), e);
        String message = e.getMessage();
        return Result.fail(message);
    }

    /**
     * Get请求参数异常统一处理
     */
    @ExceptionHandler(value = RequestParamsException.class)
    public Result<Object> requestParamsException(RequestParamsException e) {
        log.error(e.getMessage(), e);
        String message = e.getMessage();
        return Result.fail(message);
    }


    /**
     * 限流拒绝统一处理
     * <p>
     * 拦截器在 preHandle 阶段抛出，此处转成正常 Result 返回（走 CryptoResAdvice 加密），
     * 前端解密后即可拿到提示语，与业务错误同一处理链路。
     */
    @ExceptionHandler(value = RateLimitException.class)
    public Result<Object> rateLimitException(RateLimitException e) {
        log.warn("rate limit rejected :: {}", e.getMessage());
        return Result.fail(e.getMessage());
    }


    /**
     * valid 统一校验异常处理
     */
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public Result<Object> methodArgumentNotValidException(MethodArgumentNotValidException e) {
        log.error(e.getMessage(), e);
        String message = Objects.requireNonNull(e.getBindingResult().getFieldError()).getDefaultMessage();
        return Result.fail(message);
    }
}
