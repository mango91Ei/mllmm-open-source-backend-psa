package com.mllmm.opensource.api.psa.model.vo;

import lombok.Data;

/**
 * 生月（出生月份--阴历）定诸星
 *
 * @author mango
 * @date 2023/12/20
 */
@Data
public class MonthOfBirthStarsVo {


    /**
     * 左辅星
     */
    private String zuoFu;
    /**
     * 右弼星
     */
    private String youBi;
    /**
     * 天刑星
     */
    private String tianXing;

    /**
     * 天姚星
     */
    private String tianYao;

    /**
     * 天巫星
     */
    private String tianWu;

    /**
     * 天月星
     */
    private String tianYue;

    /**
     * 天月星
     */
    private String yinSha;

}
