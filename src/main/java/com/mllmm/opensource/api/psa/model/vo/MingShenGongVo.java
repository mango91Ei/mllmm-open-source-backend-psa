package com.mllmm.opensource.api.psa.model.vo;

import lombok.Data;

/**
 * 定命宫身宫所在地支位 vo
 *
 * @author mango
 * @date 2023/12/15
 */
@Data
public class MingShenGongVo {

    /**
     * 命宫
     */
    private String mingGong;

    /**
     * 身宫
     */
    private String shenGong;
}
