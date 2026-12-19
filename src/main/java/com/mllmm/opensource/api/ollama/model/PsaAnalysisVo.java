package com.mllmm.opensource.api.ollama.model;

import lombok.Builder;
import lombok.Data;

import java.util.LinkedHashMap;
import java.util.List;

/**
 * 解盘结果：模型原始输出 + 16 字段收口结果 + 收口备注 + 推理耗时
 *
 * @author mango
 */
@Data
@Builder
public class PsaAnalysisVo {

    /**
     * 模型原始输出文本（未收口，供审计与调试）
     */
    private String raw;

    /**
     * 收口后的 16 字段有序结果（键序与训练规范 FIELD_ORDER 一致）
     */
    private LinkedHashMap<String, String> analysis;

    /**
     * 收口层处理备注（缺失补空 / 未知字段丢弃 / 基础字段回填）
     */
    private List<String> notes;

    /**
     * 模型推理耗时（毫秒，不含排盘投影）
     */
    private long modelElapsedMs;
}
