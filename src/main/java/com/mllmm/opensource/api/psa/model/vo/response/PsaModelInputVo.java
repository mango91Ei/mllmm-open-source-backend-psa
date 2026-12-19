package com.mllmm.opensource.api.psa.model.vo.response;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * wh-ai-psa 解盘模型的标准入参（23 字段紧凑投影结构）
 *
 * @author mango
 */
@Data
public class PsaModelInputVo {

    @JSONField(ordinal = 1)
    private String 出生;
    @JSONField(ordinal = 2)
    private String 性别;
    @JSONField(ordinal = 3)
    private String 化禄;
    @JSONField(ordinal = 4)
    private String 化权;
    @JSONField(ordinal = 5)
    private String 化科;
    @JSONField(ordinal = 6)
    private String 化忌;
    @JSONField(ordinal = 7)
    private String 命宫;
    @JSONField(ordinal = 8)
    private String 身宫;
    @JSONField(ordinal = 9)
    private String 五行局;
    @JSONField(ordinal = 10)
    private String 阴阳;
    @JSONField(ordinal = 11)
    private String 命主;
    @JSONField(ordinal = 12)
    private String 身主;
    @JSONField(ordinal = 13)
    private String 紫微星;
    @JSONField(ordinal = 14)
    private String 四柱信息;
    @JSONField(ordinal = 15)
    private String 农历生辰;
    @JSONField(ordinal = 16)
    private String 先天卦;
    @JSONField(ordinal = 17)
    private String 后天卦;
    @JSONField(ordinal = 18)
    private Map<String, GongModelVo> 十二宫 = new LinkedHashMap<>();

    @JSONField(ordinal = 19)
    private String 时辰经络;
    @JSONField(ordinal = 20)
    private String 当令脏腑;
    @JSONField(ordinal = 21)
    private String 五行偏盛;
    @JSONField(ordinal = 22)
    private String 四化落宫;
    @JSONField(ordinal = 23)
    private String 空宫借宫;

    /**
     * 十二宫中的单宫入参：宫名 / 天干 / 大限 / 主星 / 诸星
     */
    @Data
    public static class GongModelVo {
        @JSONField(ordinal = 1)
        private String 宫名;
        @JSONField(ordinal = 2)
        private String 天干;
        @JSONField(ordinal = 3)
        private String 大限;
        @JSONField(ordinal = 4)
        private String 主星;
        @JSONField(ordinal = 5)
        private String 诸星;
    }
}
