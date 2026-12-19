package com.mllmm.opensource.api.utils.crypto;


import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

/**
 * 响应数据加密
 *
 * @author mango
 */
@Slf4j
@ControllerAdvice
public class CryptoResAdvice implements ResponseBodyAdvice<Object> {

    /**
     * 密钥
     */
    @Value("${crypto.aes.key}")
    private String aesKey;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean supports(MethodParameter returnType, Class converterType) {
        // 标记 @NoEncrypt 的控制器 / 方法，响应体保持明文，不做加密
        Class<?> containingClass = returnType.getContainingClass();
        if (containingClass != null && containingClass.isAnnotationPresent(NoEncrypt.class)) return false;
        if (returnType.hasMethodAnnotation(NoEncrypt.class)) return false;

        // 其余响应统一加密（可根据需要添加自定义注解控制）
        return true;
    }

    /**
     * 在Json返回之前，对数据进行加密
     */
    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {

        if (body == null) return null;

        try {

            // 对数据进行加密
            return BusinessAesUtil.encrypt(objectMapper.writeValueAsString(body), aesKey);

        } catch (Exception e) {

            // 加密失败时返回原始对象
            log.error("返回值数据加密失败::" + e.getMessage());
            return body;
        }
    }
}
