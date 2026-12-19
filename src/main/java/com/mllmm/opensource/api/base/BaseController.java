package com.mllmm.opensource.api.base;


import com.mllmm.opensource.api.error.request.RequestParamsException;
import com.mllmm.opensource.api.utils.crypto.BusinessAesUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;

import javax.annotation.Resource;

import static cn.hutool.core.util.ObjectUtil.isEmpty;
import static com.alibaba.fastjson.JSON.parseObject;
import static com.mllmm.opensource.api.utils.ErrorMsg.REQUEST_PARAM_NOT_NULL;
import static com.mllmm.opensource.api.utils.GlobalCons.SYS_CODE;
import static com.mllmm.opensource.api.utils.GlobalCons.SYS_CODE_ERROR;
import static org.apache.commons.lang3.StringUtils.isBlank;

/**
 * Controller 基类
 *
 * @author mango
 * {@code @date} 2023/12/15
 */
public abstract class BaseController {

    /**
     * 密钥
     */
    @Value("${crypto.aes.key}")
    private String aesKey;


    /**
     * 解密请求参数
     */
    protected String getDecryptContent(String content) throws Exception {

        return BusinessAesUtil.decrypt(content, aesKey);
    }


    /**
     * 校验系统码
     *
     * <p>sysCode 不是「合法 Base64 + 合法 AES 密文」时，Base64 解码与 {@code Cipher.doFinal}
     * 会抛出 {@link IllegalArgumentException} / {@code BadPaddingException}，
     * 其 message 属 JDK 实现细节（如 {@code Illegal base64 character 21}、
     * {@code Input length must be multiple of 16 when decrypting with padded cipher}、
     * {@code Last unit does not have enough valid bits}）。
     * 这类输入与「系统码错误」语义等价，此处统一兜底为 {@code false}，
     * 由调用方给出统一的业务文案，不再把解码/解密异常原样外泄。</p>
     */
    protected boolean validateSysCode(String sysCode) {

        if (StringUtils.isBlank(sysCode)) return false;

        try {

            return getDecryptContent(sysCode).equals(SYS_CODE);

        } catch (Exception e) {

            return false;
        }
    }


    /**
     * 验证系统码
     */
    protected void validateRequestSysCode(BaseEncryptedDto dto) throws Exception {

        /* 判断请求参数 */
        String encryptedData = dto.getEncryptedData();
        if (isBlank(encryptedData)) throw new RequestParamsException(REQUEST_PARAM_NOT_NULL);

        /* 解析请求参数 */
        CacheCleanDto codeDto = parseObject(getDecryptContent(encryptedData), CacheCleanDto.class);
        if (isEmpty(codeDto)) throw new RequestParamsException(REQUEST_PARAM_NOT_NULL);

        /* 校验系统码 */
        String sysCode = codeDto.getSysCode();
        if (!validateSysCode(sysCode)) throw new RequestParamsException(SYS_CODE_ERROR);
    }
}
