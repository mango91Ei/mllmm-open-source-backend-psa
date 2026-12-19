package com.mllmm.opensource.api.ollama.client;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.mllmm.opensource.api.ollama.config.OllamaProperties;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * Ollama /api/chat 客户端（同步阻塞，单轮 system+user → assistant）
 *
 * @author mango
 */
@Component
public class OllamaChatClient {

    private static final MediaType JSON_MEDIA = MediaType.parse("application/json; charset=utf-8");

    private final OkHttpClient client;
    private final OllamaProperties props;

    public OllamaChatClient(OkHttpClient shared, OllamaProperties props) {
        this.props = props;
        /* 复用全局连接池，仅按模型推理时长放宽读写超时 */
        this.client = shared.newBuilder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .readTimeout(props.getReadTimeoutSeconds(), TimeUnit.SECONDS)
                .build();
    }

    /**
     * 发送一轮对话，返回 assistant 文本。
     *
     * <p>调用失败（网络 / HTTP / 协议层）统一抛 {@link OllamaCallException}。</p>
     */
    public String chat(String system, String user) {

        JSONArray messages = new JSONArray();
        messages.add(message("system", system));
        messages.add(message("user", user));

        JSONObject options = new JSONObject(true);
        options.put("num_predict", props.getNumPredict());
        options.put("temperature", props.getTemperature());
        options.put("top_p", props.getTopP());
        options.put("repeat_penalty", props.getRepeatPenalty());

        JSONObject body = new JSONObject(true);
        body.put("model", props.getModel());
        body.put("stream", false);
        body.put("messages", messages);
        body.put("options", options);

        Request request = new Request.Builder()
                .url(props.getUrl())
                .post(RequestBody.create(JSON_MEDIA, body.toJSONString()))
                .build();

        try (Response response = client.newCall(request).execute()) {

            if (!response.isSuccessful() || response.body() == null) {
                throw new OllamaCallException("HTTP " + response.code());
            }

            JSONObject out = JSON.parseObject(response.body().string());
            if (out.containsKey("error")) {
                throw new OllamaCallException(out.getString("error"));
            }

            JSONObject msg = out.getJSONObject("message");
            if (msg == null || msg.getString("content") == null) {
                throw new OllamaCallException("响应缺少 message.content");
            }
            return msg.getString("content");

        } catch (OllamaCallException e) {
            throw e;
        } catch (Exception e) {
            throw new OllamaCallException(e.getMessage(), e);
        }
    }

    private static JSONObject message(String role, String content) {
        JSONObject m = new JSONObject(true);
        m.put("role", role);
        m.put("content", content);
        return m;
    }

    /**
     * Ollama 调用异常（网络 / HTTP / 协议层统一包装）
     */
    public static class OllamaCallException extends RuntimeException {

        public OllamaCallException(String message) {
            super(message);
        }

        public OllamaCallException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
