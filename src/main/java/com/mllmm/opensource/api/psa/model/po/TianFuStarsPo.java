package com.mllmm.opensource.api.psa.model.po;

import lombok.Data;

import java.io.Serializable;

/**
 * 安天府诸星表 随天府星而安之诸星
 *
 * @author mango
 * {@code @date} 2023/12/19
 */
@Data
public class TianFuStarsPo implements Serializable {

    /**
     * 主键
     */
    private String id;

    /**
     * 天府星 所在地址
     */
    private String tianFuDiZhi;

    /**
     * 太阴星
     */
    private String taiYin;

    /**
     * 贪狼星
     */
    private String tanLang;
    /**
     * 巨门星
     */
    private String juMen;

    /**
     * 天相星
     */
    private String tianXiang;

    /**
     * 天梁星
     */
    private String tianLiang;
    /**
     * 七杀星
     */
    private String qiSha;
    /**
     * 破军星
     */
    private String poJun;
}
