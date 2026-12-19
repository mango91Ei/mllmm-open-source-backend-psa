package com.mllmm.opensource.api.psa.controller;

import com.mllmm.opensource.api.base.BaseController;
import com.mllmm.opensource.api.base.BaseEncryptedDto;
import com.mllmm.opensource.api.error.request.RequestParamsException;
import com.mllmm.opensource.api.psa.model.dto.PsaRequestDto;
import com.mllmm.opensource.api.psa.model.vo.response.PsaModelInputVo;
import com.mllmm.opensource.api.psa.model.vo.response.PsaPalace12ResVo;
import com.mllmm.opensource.api.psa.service.PsaStartPointService;
import com.mllmm.opensource.api.psa.utils.PsaModelProjectionUtil;
import com.mllmm.opensource.api.utils.Result;
import com.mllmm.opensource.api.utils.VerifyRequestParams;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import static cn.hutool.core.util.ObjectUtil.isEmpty;
import static com.alibaba.fastjson.JSON.parseObject;
import static com.mllmm.opensource.api.utils.ErrorMsg.*;
import static com.mllmm.opensource.api.utils.VerifyRequestParams.isValidGender;
import static org.apache.commons.lang3.StringUtils.isBlank;

/**
 * 紫微斗数（开源排盘版）
 *
 * @author mango
 * {@code @date} 2023/05/19
 */
@Slf4j
@RestController
@RequestMapping("api/psa")
public class PsaStartPointController extends BaseController {

    /**
     * 紫微斗数星辰排列服务
     */
    @Resource
    PsaStartPointService psaStartPointService;

    /**
     * 紫微斗数 星辰排列
     */
    @PostMapping("arrange")
    public Result<Object> arrange(@RequestBody BaseEncryptedDto dto, HttpServletRequest servletRequest) {

        try {

            /* 判断请求参数 */
            String encryptedData = dto.getEncryptedData();
            if (isBlank(encryptedData)) throw new RequestParamsException(REQUEST_PARAM_NOT_NULL);

            /* 解析请求参数 */
            PsaRequestDto psaRequestDto = parseObject(getDecryptContent(encryptedData), PsaRequestDto.class);
            if (isEmpty(psaRequestDto)) throw new RequestParamsException(REQUEST_PARAM_NOT_NULL);

            /* 处理入参日期 */
            String arrangeDate = psaRequestDto.getArrangeDate();
            if (isBlank(arrangeDate)) throw new RequestParamsException(DATE_NOT_NULL);
            boolean validDateTime = VerifyRequestParams.isValidDateTime(arrangeDate);
            if (!validDateTime) throw new RequestParamsException(INVALID_DATE_TIME_FORMAT);

            /*
             * 日期须落在可排盘范围内。
             * 早于农历数据基准日（1900-01-31）或晚于 2100-12-31 的日期无法可信换算农历，
             * 此处前置拦截并给出统一业务文案，避免内部农历表越界文案外泄。
             */
            if (!VerifyRequestParams.isSupportedArrangeDate(arrangeDate)) {
                throw new RequestParamsException(DATE_OUT_OF_RANGE);
            }

            /* 处理入参性别 */
            String gender = psaRequestDto.getGender();
            if (isBlank(gender)) throw new RequestParamsException(GENDER_NOT_NULL);
            boolean validGender = isValidGender(gender);
            if (!validGender) throw new RequestParamsException(INVALID_GENDER_FORMAT);

            /* 处理系统码 */
            boolean isSysCodeValid = validateSysCode(psaRequestDto.getSysCode());
            if (!isSysCodeValid) throw new RequestParamsException(SYS_CODE_ERROR);

            return psaStartPointService.arrange(psaRequestDto, servletRequest);

        } catch (RequestParamsException e) {

            /* 业务校验异常：下发统一的业务文案 */
            log.warn("arrange rejected :: {}", e.getMessage());
            return Result.fail(e.getMessage());

        } catch (Exception e) {

            /*
             * 技术异常：只落服务端日志，对外给出统一兜底文案，
             * 不泄露 JDK / 三方库内部文案。
             */
            log.error("arrange failed ::", e);
            return Result.fail(ARRANGE_FAILED);
        }
    }

    /**
     * 紫微斗数 - 排盘并投影为解盘模型入参。 用于模型解析
     */
    @PostMapping("arrangeInModel")
    public Result<Object> arrangeInModel(@RequestBody BaseEncryptedDto dto, HttpServletRequest servletRequest) {

        try {

            /* 1. 解密入参（复用 arrange 的口径） */
            String encryptedData = dto == null ? null : dto.getEncryptedData();
            if (isBlank(encryptedData)) throw new RequestParamsException(REQUEST_PARAM_NOT_NULL);

            PsaRequestDto req = parseObject(getDecryptContent(encryptedData), PsaRequestDto.class);
            if (isEmpty(req)) throw new RequestParamsException(REQUEST_PARAM_NOT_NULL);

            /* 2. 调用排盘（arrange 内部已做日期/性别/范围/系统码校验与异常兜底） */
            Result<Object> arranged = arrange(dto, servletRequest);

            if (arranged == null || !arranged.isOk() || arranged.getResult() == null || !(arranged.getResult() instanceof PsaPalace12ResVo)) {
                log.error("arrangeInModel :: 排盘未返回有效 PsaPalace12ResVo :: {}", arranged == null ? null : arranged.getMessage());
                return Result.fail(ARRANGE_FAILED);
            }

            /* 3. PsaPalace12ResVo → 23 字段模型入参（确定性投影） */
            PsaPalace12ResVo chart = (PsaPalace12ResVo) arranged.getResult();
            PsaModelInputVo input = PsaModelProjectionUtil.project(chart, req.getArrangeDate(), req.getGender());

            return Result.ok(input, "排盘投影成功");

        } catch (RequestParamsException e) {

            log.warn("arrangeInModel rejected :: {}", e.getMessage());
            return Result.fail(e.getMessage());
        } catch (Exception e) {

            log.error("arrangeInModel failed ::", e);
            return Result.fail(ARRANGE_FAILED);
        }
    }
}
