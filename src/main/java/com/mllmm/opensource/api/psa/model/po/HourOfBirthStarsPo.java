package com.mllmm.opensource.api.psa.model.po;

import lombok.Data;

import java.io.Serializable;

/**
 * 生时（出生时辰 -- 子 丑 寅 卯...）诸星
 *
 * @author mango
 * {@code @date} 2023/12/20
 */
@Data
public class HourOfBirthStarsPo implements Serializable {

    private String id;

    /**
     * 时支
     */
    private String shiZhi;

    /**
     * 年支
     */
    private String nianZhi;

    /**
     * 文昌
     */
    private String wenChang;

    /**
     * 文曲
     */
    private String wenQu;

    /**
     * 火星
     */
    private String huoXing;

    /**
     * 铃星
     */
    private String lingXing;

    /**
     * 地劫
     */
    private String diJie;

    /**
     * 地空
     */
    private String diKong;

    /**
     * 台辅
     */
    private String taiFu;

    /**
     * 封诰
     */
    private String fengHao;
}
