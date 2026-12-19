package com.mllmm.opensource.api.ollama.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 解盘模型（Ollama）配置
 *
 * @author mango
 */
@Data
@Component
@ConfigurationProperties(prefix = "ollama")
public class OllamaProperties {

    /**
     * Ollama /api/chat 地址
     */
    private String url = "http://127.0.0.1:11434/api/chat";

    /**
     * 解盘模型名
     */
    private String model = "wh-ai-psa:latest";

    /**
     * 最大生成 token 数（防长输出截断，与训练推理口径一致）
     */
    private int numPredict = 4096;

    /**
     * 采样温度（解盘固定 0，保证确定性输出）
     */
    private double temperature = 0;

    /**
     * nucleus 采样上限（与训练推理口径一致）
     */
    private double topP = 1;

    /**
     * 重复惩罚（与训练推理口径一致）
     */
    private double repeatPenalty = 1.1;

    /**
     * 模型推理读超时（秒）
     */
    private int readTimeoutSeconds = 600;
}
