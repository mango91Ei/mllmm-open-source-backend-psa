package com.mllmm.opensource.api.psa.model.vo;

import lombok.Data;

/**
 * 安紫微诸星表 随紫微星而安之诸星  SupremePurpleStar
 *
 * @author mango
 * @date 2023/12/18
 */
@Data
public class SPSDecideStarsVo {

    /**
     * 天机星所在地支宫
     */
    private String tianJi;

    /**
     * 太阳星所在地支宫
     */
    private String taiYang;

    /**
     * 武曲星所在地支宫
     */
    private String wuQu;

    /**
     * 天同星所在地支宫
     */
    private String tianTong;

    /**
     * 廉贞星所在地支宫
     */
    private String lianZhen;
    /**
     * 天府星所在地支宫
     */
    private String tianFu;
}
