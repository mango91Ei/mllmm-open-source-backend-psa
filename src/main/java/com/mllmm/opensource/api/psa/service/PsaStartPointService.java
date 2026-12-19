package com.mllmm.opensource.api.psa.service;


import com.mllmm.opensource.api.psa.model.dto.PsaRequestDto;
import com.mllmm.opensource.api.utils.Result;

import javax.servlet.http.HttpServletRequest;

/**
 * 紫微斗数星辰排列
 *
 * @author mango
 * {@code @date} 2023/12/19
 */
public interface PsaStartPointService {

    /**
     * 排命宫{直接查数据库}
     *
     * @param param          请求参数
     * @param servletRequest request
     * @return 紫微命盘
     */
    Result<Object> arrange(PsaRequestDto param,HttpServletRequest servletRequest) throws Exception;
}
