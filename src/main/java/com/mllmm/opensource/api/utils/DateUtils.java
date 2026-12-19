package com.mllmm.opensource.api.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import static com.mllmm.opensource.api.utils.GlobalCons.*;

/**
 * 时间工具类
 *
 * @author mango
 */
public class DateUtils extends org.apache.commons.lang3.time.DateUtils {

    /**
     * 年月日
     */
    public static String YYYY_MM_DD = "yyyy-MM-dd";

    /**
     * 日期格式化  年月日 时分秒
     */
    public static final String Y_M_D_H_M_S = "yyyy-MM-dd HH:mm:ss";

    /**
     * 阿拉伯数字月
     */
    public static final String ARABIC_NUMERALS_MONTH = "arabicNumeralsMonth";

    /**
     * 阿拉伯数字日
     */
    public static final String ARABIC_NUMERALS_DAY = "arabicNumeralsDay";


    /**
     * 地支对应的数字
     */
    public static final String DI_ZHI_TO_NUMBER = "diZhiToNumber";

    /**
     * 年
     */
    public static final String YEAR = "year";

    /**
     * 月
     */
    public static final String MONTH = "month";

    /**
     * 日
     */
    public static final String DAY = "day";

    /**
     * 时
     */
    public static final String HOUR = "hour";

    /**
     * 日期格式化 年月日
     */
    public static final String Y_M_D = "yyyy-MM-dd";



    /**
     * 获取当前日期, 默认格式为yyyy-MM-dd
     */
    public static String getDate() {
        return dateTimeNow(YYYY_MM_DD);
    }


    public static String dateTimeNow(final String format) {
        return parseDateToStr(format, new Date());
    }


    public static String parseDateToStr(final String format, final Date date) {
        return new SimpleDateFormat(format).format(date);
    }

    public static Date dateTime(final String format, final String ts) {
        try {
            return new SimpleDateFormat(format).parse(ts);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }


    /**
     * 将当前日期阳历转农历
     */
    public static Map<String, String> getDateInfo() {

        Map<String, String> map = new HashMap<>();

        // 将当前日期格式化为{年月日时分秒}
        String format = new SimpleDateFormat(Y_M_D_H_M_S, Locale.CHINESE).format(new Date());

        // 年
        String year = format.substring(0, 4);

        // 月
        String month = format.substring(5, 7);

        // 日
        String day = format.substring(8, 10);

        // 时
        String hour = format.substring(11, 13);

        // 将年月日转换为农历
        String lunarDateString = LrLunarUtil.getLunarDateString(Integer.parseInt(year), Integer.parseInt(month), Integer.parseInt(day));

        // 根据分隔符分割农历日期
        String[] split = lunarDateString.split(PUBLIC_DATA_SPLIT);

        map.put(YEAR, split[0]);
        map.put(MONTH, split[1]);
        map.put(DAY, split[2]);
        map.put(HOUR, getShiZhi(Integer.parseInt(hour)));

        // 将中文数字月转换为阿拉伯数字月
        String arabicNumeralsMonth = getArabicNumerals(split[1]);

        // 将中文数字日转换为阿拉伯数字日
        String arabicNumeralsDay = getArabicNumerals(split[2]);

        // 阿拉伯数字月
        map.put(ARABIC_NUMERALS_MONTH, arabicNumeralsMonth);

        // 阿拉伯数字日
        map.put(ARABIC_NUMERALS_DAY, arabicNumeralsDay);

        // 地支对应的数字
        map.put(DI_ZHI_TO_NUMBER, diZhiToNumber(getShiZhi(Integer.parseInt(hour))));

        return map;
    }

    /**
     * 获取当前年月日
     */
    public static String getCurrentYMD() {

        return new SimpleDateFormat(Y_M_D, Locale.CHINESE).format(new Date());
    }

    /**
     * 获取当前小时对应的地支时辰
     *
     * @param currentHour 当前小时
     * @return 地支时辰
     */
    public static String getShiZhi(Integer currentHour) {


        if (currentHour >= 1 && currentHour < 3) {

            return "丑";
        } else if (currentHour >= 3 && currentHour < 5) {

            return "寅";
        } else if (currentHour >= 5 && currentHour < 7) {

            return "卯";
        } else if (currentHour >= 7 && currentHour < 9) {

            return "辰";
        } else if (currentHour >= 9 && currentHour < 11) {

            return "巳";
        } else if (currentHour >= 11 && currentHour < 13) {

            return "午";
        } else if (currentHour >= 13 && currentHour < 15) {

            return "未";
        } else if (currentHour >= 15 && currentHour < 17) {

            return "申";
        } else if (currentHour >= 17 && currentHour < 19) {

            return "酉";
        } else if (currentHour >= 19 && currentHour < 21) {

            return "戌";
        } else if (currentHour >= 21 && currentHour < 23) {

            return "亥";
        }

        if (currentHour >= 23 || currentHour == 0) {

            return "子";
        }

        return NULL_STR;
    }

    /**
     * 中文数字转阿拉伯数字
     *
     * @param chineseNumber 中文数字
     * @return 阿拉伯数字
     */
    public static String getArabicNumerals(String chineseNumber) {

        switch (chineseNumber) {
            case "一":
            case "初一":
                return "1";
            case "二":
            case "初二":
                return "2";
            case "三":
            case "初三":
                return "3";
            case "四":
            case "初四":
                return "4";
            case "五":
            case "初五":
                return "5";
            case "六":
            case "初六":
                return "6";
            case "七":
            case "初七":
                return "7";
            case "八":
            case "初八":
                return "8";
            case "九":
            case "初九":
                return "9";
            case "十":
            case "初十":
                return "10";
            case "十一":
                return "11";
            case "十二":
                return "12";
            case "十三":
                return "13";
            case "十四":
                return "14";
            case "十五":
                return "15";
            case "十六":
                return "16";
            case "十七":
                return "17";
            case "十八":
                return "18";
            case "十九":
                return "19";
            case "廿十":
                return "20";
            case "廿一":
                return "21";
            case "廿二":
                return "22";
            case "廿三":
                return "23";
            case "廿四":
                return "24";
            case "廿五":
                return "25";
            case "廿六":
                return "26";
            case "廿七":
                return "27";
            case "廿八":
                return "28";
            case "廿九":
                return "29";
            case "三十":
            case "卅十":
                return "30";
            case "三一":
            case "三十一":
            case "卅十一":
                return "31";
            default:
                return NULL_STR;
        }
    }

    public static String diZhiToNumber(String diZhi) {

        switch (diZhi) {
            case "子":
                return "1";
            case "丑":
                return "2";
            case "寅":
                return "3";
            case "卯":
                return "4";
            case "辰":
                return "5";
            case "巳":
                return "6";
            case "午":
                return "7";
            case "未":
                return "8";
            case "申":
                return "9";
            case "酉":
                return "10";
            case "戌":
                return "11";
            case "亥":
                return "12";
            default:
                return NULL_STR;
        }

    }
}
