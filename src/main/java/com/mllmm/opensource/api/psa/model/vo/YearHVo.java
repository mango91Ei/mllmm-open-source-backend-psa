package com.mllmm.opensource.api.psa.model.vo;

import lombok.Data;

/**
 * 天干 返回值
 *
 * @author mango
 * @date 2023/12/15
 */
@Data
public class YearHVo {

    /**
     * 阴阳
     */
    private String yinYang;

    /**
     * 方位
     */
    private String location;

    /**
     * 五行
     */
    private String fiveElement;

}
