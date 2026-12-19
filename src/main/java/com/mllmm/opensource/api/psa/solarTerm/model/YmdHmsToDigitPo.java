package com.mllmm.opensource.api.psa.solarTerm.model;

import lombok.Data;

/**
 * 年月日时分秒 转 数字值
 *
 * @author mango
 * {@code @date} 2025/4/1 14:02
 */
@Data
public class YmdHmsToDigitPo {

    /**
     * 数字年
     */
    private Integer digitYear;

    /**
     * 数字月
     */
    private Integer digitMonth;

    /**
     * 数字日
     */
    private Integer digitDay;

    /**
     * 数字时
     */
    private Integer digitHour;

    /**
     * 数字分
     */
    private Integer digitMinute;

    /**
     * 秒
     */
    private Integer digitSecond;

    /**
     * 整数转换年月日
     */
    private Integer integerParseYmd;
}
