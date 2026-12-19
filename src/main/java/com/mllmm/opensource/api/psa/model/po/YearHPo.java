package com.mllmm.opensource.api.psa.model.po;

import lombok.Data;

import java.io.Serializable;

/**
 * 天干
 *
 * @author mango
 * {@code @date} 2023/12/15
 */
@Data
public class YearHPo implements Serializable {

    private String id;

    /**
     * 天干名称
     */
    private String name;

    /**
     * 阴阳
     */
    private String yinYang;
    /**
     * 五行
     */
    private String wuXing;

    /**
     * 方位
     */
    private String location;
}
