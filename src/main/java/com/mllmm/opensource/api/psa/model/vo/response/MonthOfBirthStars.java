package com.mllmm.opensource.api.psa.model.vo.response;

import lombok.Data;

/**
 * 生月（出生月份--阴历）定诸星
 *
 * @author mango
 * {@code @date} 2023/12/20
 */
@Data
public class MonthOfBirthStars {

    /**
     * 左辅
     */
    private String 左辅;

    /**
     * 右弼
     */
    private String 右弼;

    /**
     * 天刑
     */
    private String 天刑;

    /**
     * 天姚
     */
    private String 天姚;

    /**
     * 天巫
     */
    private String 天巫;

    /**
     * 天月
     */
    private String 天月;

    /**
     * 阴煞
     */
    private String 阴煞;

    /**
     * 解神（月系）
     */
    private String 解神;
}
