package com.mllmm.opensource.api.psa.model.vo.response;

import lombok.Data;

/**
 * 十天干所在十二地支宫的
 *
 * @author mango
 * @date 2023/12/20
 */
@Data
public class YearHDecidePalace12 {

    /**
     * 子
     */
    private String 子;

    /**
     * 丑
     */
    private String 丑;

    /**
     * 寅
     */
    private String 寅;
    /**
     * 卯
     */
    private String 卯;

    /**
     * 辰
     */
    private String 辰;

    /**
     * 巳
     */
    private String 巳;

    /**
     * 午
     */
    private String 午;
    /**
     * 未
     */
    private String 未;

    /**
     * 申
     */
    private String 申;

    /**
     * 酉
     */
    private String 酉;

    /**
     * 戌
     */
    private String 戌;

    /**
     * 亥
     */
    private String 亥;

    /**
     * 按地支取该宫天干
     *
     * @param branch 地支（子/丑/…/亥）
     * @return 宫干；入参非地支时返回空串
     */
    public String getByBranch(String branch) {
        switch (branch) {
            case "子":
                return 子;
            case "丑":
                return 丑;
            case "寅":
                return 寅;
            case "卯":
                return 卯;
            case "辰":
                return 辰;
            case "巳":
                return 巳;
            case "午":
                return 午;
            case "未":
                return 未;
            case "申":
                return 申;
            case "酉":
                return 酉;
            case "戌":
                return 戌;
            case "亥":
                return 亥;
            default:
                return "";
        }
    }
}
