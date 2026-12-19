package com.mllmm.opensource.api.psa.model.po.req;

import lombok.Data;
import lombok.ToString;

/**
 * 紫微斗数请求入参转换实体
 *
 * @author mango
 * {@code @date} 2023/12/19
 */
@ToString
@Data
public class PsaRequestPo {

    /**
     * 年干
     */
    private String yearH;

    /**
     * 年支
     */
    private String yearE;

    /**
     * 出生年
     */
    private String yearOfBirth;

    /**
     * 出生月 阿拉伯数字
     */
    private String monthOfBirth;

    /**
     * 出生日 阿拉伯数字
     */
    private String dayOfBirth;

    /**
     * 出生时
     */
    private String timeOfBirth;

    /**
     * 出生时对应的地支
     */
    private String hourE;

    /**
     * 男女
     */
    private String gender;

    /**
     * 排列的年月日时分秒
     */
    private String arrangeDate;

    /**
     * 是否为闰月
     */
    private String isLeapMonth;
}
