package com.mllmm.opensource.api.utils;

import com.mllmm.opensource.api.utils.enums.RCodeEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一返回结果集
 *
 * @author mango
 * @date 2023/11/1
 */

@Data
@NoArgsConstructor
public class Result<T> {

    /**
     * 结果码
     */
    private Integer code;

    /**
     * 结果信息
     */
    private String message;

    /**
     * 结果数据
     */
    private T result;

    /**
     * 时间戳
     */
    private long timestamp;


    protected static <T> Result<T> build(T data) {
        Result<T> result = new Result<T>();
        if (data != null) {
            result.setResult(data);
        }
        return result;
    }

    public static <T> Result<T> build(T body, RCodeEnum resultCodeEnum, String message) {
        Result<T> result = build(body);
        result.setCode(resultCodeEnum.getCode());
        result.setMessage(message);
        result.setTimestamp(System.currentTimeMillis());
        return result;
    }

    public static <T> Result<T> build(Integer code, String message) {
        Result<T> result = build(null);
        result.setCode(code);
        result.setMessage(message);
        result.setTimestamp(System.currentTimeMillis());
        return result;
    }

    /**
     * 成功无结果描述信息
     */
    public static <T> Result<T> ok(String message) {
        return Result.ok(null, message);
    }

    /**
     * 成功有结果描述信息
     */
    public static <T> Result<T> ok(T data, String message) {
        return build(data, RCodeEnum.SUCCESS, message);
    }

    /**
     * 失败无结果描述信息
     */
    public static <T> Result<T> fail(String message) {
        return Result.fail(null, message);
    }

    /**
     * 失败有结果描述信息
     */
    public static <T> Result<T> fail(T data, String message) {
        return build(data, RCodeEnum.FAIL, message);
    }

    public Result<T> message(String msg) {
        this.setMessage(msg);
        return this;
    }

    public Result<T> code(Integer code) {
        this.setCode(code);
        return this;
    }

    public boolean isOk() {
        return this.getCode().intValue() == RCodeEnum.SUCCESS.getCode().intValue();
    }
}
