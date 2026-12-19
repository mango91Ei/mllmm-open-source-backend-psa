package com.mllmm.opensource.api.base;

import lombok.Data;

@Data
public class BaseEncryptedDto {

    /**
     * 请求参数 -- 加密字符串
     */
    String encryptedData;
}
