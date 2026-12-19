package com.mllmm.opensource.api.psa.model.vo.response;

import lombok.Data;

import java.util.List;

/**
 * 单个地支宫位的排盘结果（十二宫共用）
 * @author mango
 * {@code @date} 2024/6/27
 */
@Data
public class GongRes {

    /**
     * 宫名（命宫 / 兄弟 / 夫妻 …）
     */
    private String 宫名;

    /**
     * 宫干
     */
    private String 天干;

    /**
     * 大限
     */
    private String 大限;

    /**
     * 诸星（星名 + 庙旺 + 四化）
     */
    private List<String> 诸星;

    /**
     * 流年
     */
    private String 流年;

    /**
     * 小限
     */
    private String 小限;

    /**
     * 是否身宫
     */
    private boolean 是否身宫;

    /**
     * 十二长生
     */
    private String 十二长生星;

    /**
     * 流年将前星
     */
    private String 流年将前星;

    /**
     * 流年岁前星
     */
    private String 流年岁前星;

    /**
     * 博士十二星
     */
    private String 十二博士星;

}
