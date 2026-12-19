package com.mllmm.opensource.api.psa.model.po;

import lombok.Data;

import java.io.Serializable;

/**
 * 定十二宫
 *
 * @author mango
 * {@code @date} 2023/12/16
 */
@Data
public class Palace12Po implements Serializable {

    private String id;

    /**
     * 命宫
     */
    private String mingGong;

    /**
     * 兄弟宫
     */
    private String xiongDi;

    /**
     * 夫妻宫
     */
    private String fuQi;

    /**
     * 子女宫
     */
    private String ziNv;

    /**
     * 财帛宫
     */
    private String caiBo;

    /**
     * 疾厄宫
     */
    private String jie;

    /**
     * 迁移宫
     */
    private String qianYi;

    /**
     * 奴仆宫
     */
    private String nuPu;

    /**
     * 事业宫
     */
    private String shiYe;

    /**
     * 田宅宫
     */
    private String tianZhai;

    /**
     * 福德宫
     */
    private String fuDe;

    /**
     * 父母宫
     */
    private String fuMu;
}
