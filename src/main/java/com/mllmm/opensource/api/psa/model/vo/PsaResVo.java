package com.mllmm.opensource.api.psa.model.vo;

import com.mllmm.opensource.api.psa.model.vo.response.*;
import lombok.Data;

import java.util.Map;

/**
 * 紫微斗数 主返回
 *
 * @author mango
 * {@code @date} 2023/12/19
 */
@Data
public class PsaResVo {

    /**
     * 阴阳
     */
    private String 阴阳;

    /**
     * 五行
     */
    private String 五行;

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
     * 兄弟宫
     */
    private String 兄弟;

    /**
     * 夫妻宫
     */
    private String 夫妻;

    /**
     * 子女宫
     */
    private String 子女;

    /**
     * 财帛宫
     */
    private String 财帛;

    /**
     * 疾厄宫
     */
    private String 疾厄;

    /**
     * 迁移宫
     */
    private String 迁移;

    /**
     * 奴仆宫
     */
    private String 交友;

    /**
     * 事业宫
     */
    private String 事业;

    /**
     * 田宅宫
     */
    private String 田宅;

    /**
     * 福德宫
     */
    private String 福德;

    /**
     * 父母宫
     */
    private String 父母;

    /**
     * 紫微星
     */
    private String 紫微星;

    /**
     * 十天干所在十二地支宫位
     */
    private YearHDecidePalace12 天干在十二宫;

    /**
     * 紫微定诸星
     */
    private SPSDecideStars 紫微定诸星;

    /**
     * 天府定诸星
     */
    private TianFuStars 天府定诸星;

    /**
     * 生时定诸星
     */
    private HourOfBirthStars 生时定诸星;

    /**
     * 生月定诸星
     */
    private MonthOfBirthStars 生月定诸星;

    /**
     * 年干定诸星
     */
    private YearHStars 年干定诸星;

    /**
     * 年支诸星
     */
    private YearEStars 年支定诸星;

    /**
     * 起大限
     */
    private StartMaximumLimit 起大限;

    /**
     * 起小限
     */
    private StartSmallLimit 起小限;


    /**
     * 年支
     */
    private String 年支;


    /**
     * 生肖
     */
    private String 生肖;


    /**
     * 是否为闰月
     */
    private String 闰月;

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
     * 子斗
     */
    private String 子斗;

    /**
     * 小流年
     */
    private Map<String, String> 流年;

    /**
     * 三台八座 恩光天贵
     */
    private Map<String, String> countFourStars;
}
