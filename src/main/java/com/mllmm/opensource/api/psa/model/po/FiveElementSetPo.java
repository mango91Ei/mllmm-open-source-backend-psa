package com.mllmm.opensource.api.psa.model.po;

import lombok.Data;

import java.io.Serializable;

/**
 * 定五行局
 *
 * @author mango
 * {@code @date} 2023/12/18
 */
@Data
public class FiveElementSetPo implements Serializable {

    /**
     * 主键id
     */
    private String id;

    /**
     * 命宫
     */
    private String mingGong;

    /**
     * 年干
     */
    private String nianGan;

    /**
     * 五行局
     */
    private String fiveElementSet;

}
