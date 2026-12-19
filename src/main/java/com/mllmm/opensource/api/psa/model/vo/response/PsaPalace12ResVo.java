package com.mllmm.opensource.api.psa.model.vo.response;

import com.mllmm.opensource.api.psa.solarTerm.model.arrange.FortuneInfos;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * @author mango
 * {@code @date} 2024/6/27 9:25
 */
@Data

public class PsaPalace12ResVo {


    /**
     * 四化
     */
    private String 化忌, 化权, 化禄, 化科;

    /**
     * 命宫
     */
    private String 命宫;

    /**
     * 身宫
     */
    private String 身宫;

    /**
     * 五行局
     */
    private String 五行局;

    /**
     * 阴阳
     */
    private String 阴阳;

    /**
     * 命主
     */
    private String 命主;

    /**
     * 身主
     */
    private String 身主;

    /**
     * 天伤
     */
    private String 天伤;

    /**
     * 天使
     */
    private String 天使;

    /**
     * 紫微星
     */
    private String 紫微星;


    /**
     * 十二宫（键为地支，宫内结构见 {@link GongRes}）
     */
    private GongRes 子;

    private GongRes 丑;

    private GongRes 寅;

    private GongRes 卯;

    private GongRes 辰;

    private GongRes 巳;

    private GongRes 午;

    private GongRes 未;

    private GongRes 申;

    private GongRes 酉;

    private GongRes 戌;

    private GongRes 亥;


    /**
     * 是否为闰月
     */
    private String 闰月;

    /**
     * 生肖
     */
    private String 生肖;

    /**
     * 年干支
     */
    private String 四柱年;

    /**
     * 月干支
     */
    private String 四柱月;

    /**
     * 日干支
     */
    private String 四柱日;

    /**
     * 时干支
     */
    private String 四柱时;

    /**
     * 农历年月日拼接结果
     */
    private String 农历日期;

    /**
     * 先天卦
     */
    private String 先天卦;

    /**
     * 后天卦
     */
    private String 后天卦;

    /**
     * 节气大运
     */
    private List<String> 节气大运表;

    /**
     * 起运时间计算
     */
    private FortuneInfos 起运时间;

    /**
     * 天使天伤表
     */
    private Map<String, String> 天使天伤表;


}
