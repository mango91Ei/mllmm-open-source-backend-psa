package com.mllmm.opensource.api.psa.solarTerm.model;

import com.mllmm.opensource.api.psa.solarTerm.model.arrange.FortuneInfos;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * 起局结果
 *
 * @author mango
 * {@code @date} 2025/3/21 9:47
 */
@Data
@ToString
public class SolarTermResponseVo {

    /**
     * 年干支
     */
    private String 年干支;

    /**
     * 月干支
     */
    private String 月干支;

    /**
     * 日干支
     */
    private String 日干支;

    /**
     * 时干支
     */
    private String 时干支;

    /**
     * 农历拼接结果
     */
    private String 农历日期;

    /**
     * 节气大运
     */
    private List<String> 节气大运表;

    /**
     * 起运时间计算
     */
    private FortuneInfos 起运时间;

}
