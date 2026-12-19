package com.mllmm.opensource.api.psa.model.vo.response;

import lombok.Data;

/**
 * 紫微星（北斗星君）定诸星
 *
 * @author mango
 * @date 2023/12/20
 */
@Data
public class SPSDecideStars {

    /**
     * 天机星
     */
    private String 天机星;

    /**
     * 太阳星
     */
    private String 太阳星;

    /**
     * 武曲星
     */
    private String 武曲星;

    /**
     * 廉贞星
     */
    private String 廉贞星;

    /**
     * 天府星 -- 临
     */
    private String 天府星;

    /**
     * 天同星
     */
    private String 天同星;
}
