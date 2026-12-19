package com.mllmm.opensource.api.psa.model.po;

import lombok.Data;

import java.io.Serializable;

/**
 * 定命宫身宫所在地支位
 *
 * @author mango
 * {@code @date} 2023/12/15
 */
@Data
public class MingShenGongPo implements Serializable {

    /**
     * 主键
     */
    private String id;

    /**
     * 生时
     */
    private String shengShi;

    /**
     * 生月
     */
    private String shengYue;

    /**
     * 命宫
     */
    private String mingGong;

    /**
     * 身宫
     */
    private String shenGong;
}
