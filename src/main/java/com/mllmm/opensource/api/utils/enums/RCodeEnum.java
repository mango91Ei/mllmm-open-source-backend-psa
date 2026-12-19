package com.mllmm.opensource.api.utils.enums;

import lombok.Getter;

/**
 * 返回值枚举
 *
 * @author mango
 * {@code @date} 2023/11/1
 */
@Getter
public enum RCodeEnum {

    /**
     * 成功
     */
    SUCCESS(200, "success"),
    /**
     * 失败
     */
    FAIL(500, "failed");


    /**
     * 结果码
     */
    private Integer code;

    /**
     * 结果信息
     */
    private String message;

    /**
     * 构造函数
     *
     * @param code    结果码
     * @param message 结果信息
     */
    RCodeEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
