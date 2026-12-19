package com.mllmm.opensource.api.psa.model.po;

import lombok.Data;

import java.io.Serializable;

/**
 * 安紫微诸星表 随紫微星而安之诸星
 *
 * @author mango
 * {@code @date} 2023/12/18
 */
@Data
public class SPSDecideStarsPo implements Serializable {

    /**
     * 主键
     */
    private String id;

    /**
     * 紫微星所在地支宫
     */
    private String sps;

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
