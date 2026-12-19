package com.mllmm.opensource.api.utils;

/**
 * 字符串工具类
 *
 * @author mango
 */
public class StringUtils extends org.apache.commons.lang3.StringUtils {

    /**
     * 处理字符串
     */
    public static String doNullStr(String str) {

        return str == null ? GlobalCons.NULL_STR : str;
    }
}
