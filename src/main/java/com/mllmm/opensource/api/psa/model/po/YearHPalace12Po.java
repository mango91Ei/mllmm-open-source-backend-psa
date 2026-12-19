package com.mllmm.opensource.api.psa.model.po;

import lombok.Data;

import java.io.Serializable;

/**
 * 按出生年（年干）定十二宫
 *
 * @author mango
 * @since 2023-12-18 16:18:10
 */
@Data
public class YearHPalace12Po implements Serializable {

    /**
     * 主键
     */
    private String id;
    /**
     * 年干
     */
    private String nianGan;
    /**
     * 子
     */
    private String zi;
    /**
     * 丑
     */
    private String chou;
    /**
     * 寅
     */
    private String yin;
    /**
     * 卯
     */
    private String mao;
    /**
     * 辰
     */
    private String chen;
    /**
     * 巳
     */
    private String si;
    /**
     * 午
     */
    private String wu;
    /**
     * 未
     */
    private String wei;
    /**
     * 申
     */
    private String shen;
    /**
     * 酉
     */
    private String you;
    /**
     * 戌
     */
    private String xu;
    /**
     * 亥
     */
    private String hai;
}

