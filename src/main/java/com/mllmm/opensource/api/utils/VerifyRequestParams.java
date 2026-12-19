package com.mllmm.opensource.api.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Pattern;

/**
 * 日期校验规则工具类
 *
 * @author mango
 * {@code @date} 2025/4/17 9:45
 */
public class VerifyRequestParams {

    /**
     * 日期格式校验规则
     */
    private static final String DATE_TIME_REGEX = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01]) " +
            "([01][0-9]|2[0-3]):[0-5][0-9]:[0-5][0-9]$";

    /**
     * 日期格式
     *
     * <p>注意：年份占位符必须是 {@code uuuu}（proleptic year）而不是 {@code yyyy}（year-of-era），
     * 否则在 {@link ResolverStyle#STRICT} 下会因缺少 era 字段而解析失败。</p>
     */
    private static final String DATE_TYPE = "uuuu-MM-dd HH:mm:ss";

    /**
     * 严格模式日期解析器
     */
    private static final DateTimeFormatter STRICT_DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern(DATE_TYPE).withResolverStyle(ResolverStyle.STRICT);

    /**
     * 可排盘最早日期（含）
     */
    public static final String MIN_SUPPORTED_DATE = "1900-01-01";

    /**
     * 可排盘最晚日期（含）
     */
    public static final String MAX_SUPPORTED_DATE = "2100-12-31";


    /**
     * 判断日期格式是否符合系统要求 格式为年月日时分秒
     */
    public static boolean isValidDateTime(String dateStr) {

        // 先做空值判断，避免 Pattern.matches 抛 NPE
        if (dateStr == null) {
            return false;
        }

        // 先用正则快速检查格式
        if (!Pattern.matches(DATE_TIME_REGEX, dateStr)) {
            return false;
        }

        // 再用严格模式的 DateTimeFormatter 检查日期有效性（日越界 / 平年 2 月 29 日一律非法）
        try {

            LocalDateTime.parse(dateStr, STRICT_DATE_TIME_FORMATTER);
            return true;

        } catch (DateTimeParseException e) {
            return false;

        }
    }

    /**
     * 判断日期是否落在排盘支持的日期区间内
     *
     * @param dateStr 已通过 {@link #isValidDateTime} 校验的日期字符串
     */
    public static boolean isSupportedArrangeDate(String dateStr) {

        if (!isValidDateTime(dateStr)) {
            return false;
        }

        LocalDate date = LocalDate.parse(dateStr.substring(0, 10));

        return !date.isBefore(LocalDate.parse(MIN_SUPPORTED_DATE))
                && !date.isAfter(LocalDate.parse(MAX_SUPPORTED_DATE));
    }

    /**
     * 判断性别是否合法
     */
    public static boolean isValidGender(String gender) {
        return "男".equals(gender) || "女".equals(gender);
    }
}
