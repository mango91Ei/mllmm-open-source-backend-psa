package com.mllmm.opensource.api.psa.model.po;

import lombok.Data;

import java.io.Serializable;

/**
 * 生月（出生月份--阴历）定诸星
 *
 * @author mango
 * {@code @date} 2023/12/20
 */
@Data
public class MonthOfBirthStarsPo implements Serializable {

    /**
     * 主键
     */
    private String id;

    /**
     * 生月
     */
    private String shengYue;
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
