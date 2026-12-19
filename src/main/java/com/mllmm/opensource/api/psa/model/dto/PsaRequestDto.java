package com.mllmm.opensource.api.psa.model.dto;

import lombok.Data;
import lombok.ToString;

/**
 * 紫微斗数 入参dto
 *
 * @author mango
 * {@code @date} 2025/4/17 10:50
 */
@Data
@ToString
public class PsaRequestDto {

    /**
     * 排列日期
     */
    String arrangeDate;

    /**
     * 性别
     */
    String gender;

    /**
     * 系统码
     */
    String sysCode;
}
