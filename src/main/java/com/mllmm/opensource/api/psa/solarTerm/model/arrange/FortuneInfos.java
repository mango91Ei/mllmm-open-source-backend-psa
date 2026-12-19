package com.mllmm.opensource.api.psa.solarTerm.model.arrange;

import lombok.Data;
import lombok.ToString;

/**
 * @author mango
 * {@code @date} 2025/4/1 13:57
 */
@Data
@ToString
public class FortuneInfos {

    /**
     * 起运年
     */
    private String 起运年;


    /**
     * 起运信息 （出生后6年4个月八字起运）
     */
    private String 起运信息;

    /**
     * 起运时间 只计算年取整数
     */
    private String 起运时间;

    /**
     * 前节气
     */
    private String 前节气;

    /**
     * 后节气
     */
    private String 后节气;

    /**
     * 节气区间
     */
    private String 节气区间;
}
