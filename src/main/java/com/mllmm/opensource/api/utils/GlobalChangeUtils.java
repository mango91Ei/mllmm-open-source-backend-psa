package com.mllmm.opensource.api.utils;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.mllmm.opensource.api.psa.solarTerm.model.YmdHmsToDigitPo;

import static com.mllmm.opensource.api.psa.solarTerm.utils.ConsQ.*;
import static com.mllmm.opensource.api.utils.GlobalCons.NULL_STR;

/**
 * @author mango
 * {@code @date} 2025/4/1 11:57
 */
public class GlobalChangeUtils {

    /**
     * 年月日 格式
     */
    private static final String YMD_FORMAT = "yyyy-MM-dd";

    /**
     * 年月日 分隔符
     */
    private static final String YMD_SPLIT = "-";

    /**
     * 时分秒 格式
     */
    private static final String HMS_FORMAT = "HH:mm:ss";

    /**
     * 时分秒 分隔符
     */
    private static final String HMS_SPLIT = ":";

    /**
     * 将中文数字转换为数字
     *
     * @param str 中文数字
     * @return 转换结果
     */
    public static Integer getIntegerByChinese(String str) {

        switch (str) {
            case "一":
            case "初一":

                return 1;
            case "二":
            case "初二":

                return 2;
            case "三":
            case "初三":

                return 3;
            case "四":
            case "初四":

                return 4;
            case "五":
            case "初五":

                return 5;
            case "六":
            case "初六":

                return 6;
            case "七":
            case "初七":

                return 7;
            case "八":
            case "初八":

                return 8;
            case "九":
            case "初九":
                return 9;
            case "十":
            case "初十":
                return 10;

            case "十一":

                return 11;
            case "十二":

                return 12;
            case "十三":

                return 13;
            case "十四":

                return 14;
            case "十五":

                return 15;
            case "十六":

                return 16;
            case "十七":

                return 17;
            case "十八":

                return 18;
            case "十九":

                return 19;
            case "二十":
            case "廿十":

                return 20;
            case "廿一":

                return 21;
            case "廿二":

                return 22;
            case "廿三":

                return 23;
            case "廿四":

                return 24;
            case "廿五":

                return 25;
            case "廿六":

                return 26;
            case "廿七":

                return 27;
            case "廿八":

                return 28;
            case "廿九":

                return 29;
            case "三十":
            case "卅十":

                return 30;
            case "三十一":
            case "卅十一":

                return 31;
        }

        return 0;
    }


    /**
     * 将年月日时分秒转换为数字 格式 2025-10-10 10:10:10
     *
     * @param date 日期
     * @return YmdHmsToDigitPo
     */
    public static YmdHmsToDigitPo changeYmdHmsToDigit(String date) {

        // 定义接收返回值
        YmdHmsToDigitPo digitPo = new YmdHmsToDigitPo();

        // 解析日期
        DateTime parse = DateUtil.parse(date, DatePattern.NORM_DATETIME_PATTERN);

        // 阳历年月日
        String strYlYmd = DateUtil.format(parse, YMD_FORMAT);

        // 将阳历年月日转换为整数
        String strYlYmdReplace = strYlYmd.replace(YMD_SPLIT, NULL_STR);
        int integerParseYmd = Integer.parseInt(strYlYmdReplace);

        // 阳历时分秒
        String strYlHms = DateUtil.format(parse, HMS_FORMAT);

        // 分割阳历年月日
        String[] splitYlYmd = strYlYmd.split(YMD_SPLIT);

        // 阳历数字年
        int digitYear = Integer.parseInt(splitYlYmd[DIGIT_0]);
        digitPo.setDigitYear(digitYear);

        // 阳历数字月
        int digitMonth = Integer.parseInt(splitYlYmd[DIGIT_1]);
        digitPo.setDigitMonth(digitMonth);

        // 阳历数字月
        int digitDay = Integer.parseInt(splitYlYmd[DIGIT_2]);
        digitPo.setDigitDay(digitDay);

        // 分割阳历时分秒
        String[] splitYlHms = strYlHms.split(HMS_SPLIT);

        // 阳历数字时
        int digitHour = Integer.parseInt(splitYlHms[DIGIT_0]);
        digitPo.setDigitHour(digitHour);

        // 阳历数字分
        int digitMinutes = Integer.parseInt(splitYlHms[DIGIT_1]);
        digitPo.setDigitMinute(digitMinutes);

        // 阳历数字秒
        int digitSeconds = Integer.parseInt(splitYlHms[DIGIT_2]);
        digitPo.setDigitSecond(digitSeconds);

        digitPo.setIntegerParseYmd(integerParseYmd);
        return digitPo;
    }
}
