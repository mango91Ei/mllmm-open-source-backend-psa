package com.mllmm.opensource.api.ollama.controller;

import com.mllmm.opensource.api.base.BaseController;
import com.mllmm.opensource.api.base.BaseEncryptedDto;
import com.mllmm.opensource.api.ollama.client.OllamaChatClient;
import com.mllmm.opensource.api.ollama.service.PsaAnalysisService;
import com.mllmm.opensource.api.psa.controller.PsaStartPointController;
import com.mllmm.opensource.api.psa.model.vo.response.PsaModelInputVo;
import com.mllmm.opensource.api.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import static com.mllmm.opensource.api.utils.ErrorMsg.ANALYSIS_FAILED;
import static com.mllmm.opensource.api.utils.ErrorMsg.ARRANGE_FAILED;

/**
 * 紫微斗数模型解盘。
 *
 * <p>入参同 arrange（出生时间+性别+系统码，加密报文）；
 * 内部复用 arrangeInModel 的排盘投影链路得到 23 字段模型入参，
 * 调用 wh-ai-psa 解盘模型，返回 16 字段收口结果。</p>
 *
 * @author mango
 */
@Slf4j
@RestController
@RequestMapping("api/psa")
public class PsaAnalysisController extends BaseController {

    /**
     * 排盘投影链路（复用 arrangeInModel，保证口径与排盘完全一致）
     */
    @Resource
    PsaStartPointController psaStartPointController;

    /**
     * 模型解盘服务
     */
    @Resource
    PsaAnalysisService psaAnalysisService;

    /**
     * 紫微斗数 - 模型解盘
     */
    @PostMapping("analyze")
    public Result<Object> analyze(@RequestBody BaseEncryptedDto dto, HttpServletRequest servletRequest) {

        try {

            /* 1. 排盘 + 投影（校验与异常兜底均由 arrangeInModel 完成） */
            Result<Object> projected = psaStartPointController.arrangeInModel(dto, servletRequest);
            if (projected == null || !projected.isOk() || !(projected.getResult() instanceof PsaModelInputVo)) {
                log.error("analyze :: 投影未返回有效 PsaModelInputVo :: {}",
                        projected == null ? null : projected.getMessage());
                return Result.fail(ARRANGE_FAILED);
            }

            /* 2. 调用解盘模型并收口 */
            return Result.ok(psaAnalysisService.analyze((PsaModelInputVo) projected.getResult()), "解盘完成");

        } catch (OllamaChatClient.OllamaCallException e) {

            log.error("analyze :: 模型调用失败 :: {}", e.getMessage());
            return Result.fail(ANALYSIS_FAILED);

        } catch (Exception e) {

            log.error("analyze failed ::", e);
            return Result.fail(ANALYSIS_FAILED);
        }
    }
}
