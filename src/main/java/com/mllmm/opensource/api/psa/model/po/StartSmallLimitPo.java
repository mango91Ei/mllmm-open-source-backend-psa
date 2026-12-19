package com.mllmm.opensource.api.psa.model.po;

import lombok.Data;

import java.io.Serializable;

/**
 * 起小
 *
 * @author mango
 * {@code @date} 2023/12/22
 */
@Data
public class StartSmallLimitPo implements Serializable {

    /**
     * 主键
     */
    private String id;

    /**
     * 年支
     */
    private String yearH;

    /**
     * 性别
     */
    private String gender;

    /**
     * 值宫
     */
    private String zhiGong;

    /**
     * 小限年
     */
    private String xiaoXian;
}
