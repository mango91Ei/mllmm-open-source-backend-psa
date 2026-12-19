package com.mllmm.opensource.api.psa.model.po;

import lombok.Data;

import java.io.Serializable;

/**
 * 年干（出生年干）定诸星
 *
 * @author mango
 * {@code @date} 2023/12/20
 */
@Data
public class YearHStarsPo implements Serializable {

    /**
     * 主键
     */
    private String id;

    /**
     * 年干
     */
    private String nianGan;

    /**
     * 禄存
     */
    private String luCun;
    /**
     * 擎羊
     */
    private String qingYang;

    /**
     * 陀螺
     */
    private String tuoLuo;
    /**
     * 天魁
     */
    private String tianKui;
    /**
     * 天越
     */
    private String tianYue;
    /**
     * 化禄
     */
    private String huaLu;
    /**
     * 化权
     */
    private String huaQuan;

    /**
     * 化科
     */
    private String huaKe;
    /**
     * 化忌
     */
    private String huaJi;

    /**
     * 天官
     */
    private String tianGuan;
    /**
     * 天福
     */
    private String tianFu;
    /**
     * 天厨
     */
    private String tianChu;
}
