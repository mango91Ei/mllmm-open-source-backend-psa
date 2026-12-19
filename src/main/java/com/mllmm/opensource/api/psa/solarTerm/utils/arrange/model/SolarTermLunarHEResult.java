package com.mllmm.opensource.api.psa.solarTerm.utils.arrange.model;

import lombok.Data;
import lombok.ToString;

/**
 * 农历干支转换结果
 *
 * @author mango
 * {@code @date} 2025/3/20 14:33
 */
@Data
@ToString
public class SolarTermLunarHEResult {

    /**
     * 生肖
     */
    private String zodiac;

    /**
     * 年干支
     */
    private String yearHE;

    /**
     * 月干支
     */
    private String monthHE;

    /**
     * 日干支
     */
    private String dayHE;

    /**
     * 时干支
     */
    private String hourHE;

    /**
     * 农历年
     */
    private String lunarYear;

    /**
     * 农历月
     */
    private String lunarMonth;

    /**
     * 农历日
     */
    private String lunarDay;

    /**
     * 农历时
     */
    private String lunarTime;

    /**
     * 农历拼接结果
     */
    private String lunarDateSplitJointResult;

    /**
     * 农历日期
     */
    private String lunarDate;

    /**
     * 年旬空位
     */
    private String yearXK;


    /**
     * 年太岁位
     */
    private String yearPositionTaiSui;

    /**
     * 月太岁位
     */
    private String taiSuiMonthPosition;

    /**
     * 日太岁位
     */
    private String taiSuiDayPosition;

    /**
     * 年纳音
     */
    private String yearNaYin;

    /**
     * 月纳音
     */
    private String monthNaYin;

    /**
     * 日纳音
     */
    private String dayNaYin;

}
