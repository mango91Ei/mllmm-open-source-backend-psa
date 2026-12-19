package com.mllmm.opensource.api.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * 农历工具类
 *
 * @author mango
 * {@code @date} 2024/6/26 8:45
 */
public class LrLunarUtil {

    // ------------------------------------------------------------------
    // 【并发修复】原实现把「农历年 / 农历月 / 农历日 / 闰月标记」放在类的 static 字段里，
    // 方法内先赋值、再在返回语句里读取，等同于把局部变量做成全局变量。
    // 并发调用时后进入的线程会覆盖前一线程的中间结果，导致农历日期错乱。
    // 现改为 getLunarDateString 内部的方法局部变量，算法与输出格式完全不变。
    // （本类与 LunarUtil 为同源双份实现，输出分隔符不同：本类用 ':'，故未合并。）
    // ------------------------------------------------------------------

    /**
     * 中文数字
     */
    private final static String[] CHINESE_NUMBER = {
            "一", "二", "三", "四", "五", "六", "七", "八", "九", "十", "十一", "十二"};

    /**
     * 中文十
     */
    private final static String[] CHINESE_TEN = {"初", "十", "廿", "卅"};

    private final static long[] LUNAR_INFO = new long[]{
            0x04bd8, 0x04ae0, 0x0a570, 0x054d5, 0x0d260,
            0x0d950, 0x16554, 0x056a0, 0x09ad0, 0x055d2, 0x04ae0, 0x0a5b6, 0x0a4d0, 0x0d250,
            0x1d255, 0x0b540, 0x0d6a0, 0x0ada2, 0x095b0, 0x14977, 0x04970, 0x0a4b0, 0x0b4b5,
            0x06a50, 0x06d40, 0x1ab54, 0x02b60, 0x09570, 0x052f2, 0x04970, 0x06566, 0x0d4a0,
            0x0ea50, 0x06e95, 0x05ad0, 0x02b60, 0x186e3, 0x092e0, 0x1c8d7, 0x0c950, 0x0d4a0,
            0x1d8a6, 0x0b550, 0x056a0, 0x1a5b4, 0x025d0, 0x092d0, 0x0d2b2, 0x0a950, 0x0b557,
            0x06ca0, 0x0b550, 0x15355, 0x04da0, 0x0a5d0, 0x14573, 0x052d0, 0x0a9a8, 0x0e950,
            0x06aa0, 0x0aea6, 0x0ab50, 0x04b60, 0x0aae4, 0x0a570, 0x05260, 0x0f263, 0x0d950,
            0x05b57, 0x056a0, 0x096d0, 0x04dd5, 0x04ad0, 0x0a4d0, 0x0d4d4, 0x0d250, 0x0d558,
            0x0b540, 0x0b5a0, 0x195a6, 0x095b0, 0x049b0, 0x0a974, 0x0a4b0, 0x0b27a, 0x06a50,
            0x06d40, 0x0af46, 0x0ab60, 0x09570, 0x04af5, 0x04970, 0x064b0, 0x074a3, 0x0ea50,
            0x06b58, 0x055c0, 0x0ab60, 0x096d5, 0x092e0, 0x0c960, 0x0d954, 0x0d4a0, 0x0da50,
            0x07552, 0x056a0, 0x0abb7, 0x025d0, 0x092d0, 0x0cab5, 0x0a950, 0x0b4a0, 0x0baa4,
            0x0ad50, 0x055d9, 0x04ba0, 0x0a5b0, 0x15176, 0x052b0, 0x0a930, 0x07954, 0x06aa0,
            0x0ad50, 0x05b52, 0x04b60, 0x0a6e6, 0x0a4e0, 0x0d260, 0x0ea65, 0x0d530, 0x05aa0,
            0x076a3, 0x096d0, 0x04bd7, 0x04ad0, 0x0a4d0, 0x1d0b6, 0x0d250, 0x0d520, 0x0dd45,
            0x0b5a0, 0x056d0, 0x055b2, 0x049b0, 0x0a577, 0x0a4b0, 0x0aa50, 0x1b255, 0x06d20,
            0x0ada0};

    /**
     * 十天干
     */
    private static final String[] Gan = new String[]{
            "甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};

    /**
     * 十二地支
     */
    private static final String[] Zhi = new String[]{
            "子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};

    /**
     * 数据表覆盖的最小农历年（配合 LUNAR_INFO 长度 150 使用）
     */
    private static final int LUNAR_TABLE_MIN_YEAR = 1900;

    /**
     * 数据表覆盖的最大农历年（配合 LUNAR_INFO 长度 150 使用）
     */
    private static final int LUNAR_TABLE_MAX_YEAR = 2049;

    /**
     * 判断年份是否落在数据表覆盖范围内
     */
    private static boolean inTableRange(int y) {
        return y >= LUNAR_TABLE_MIN_YEAR && y <= LUNAR_TABLE_MAX_YEAR;
    }

    public static String getLunarDateString(int year, int month, int day) {
        Calendar calendar = Calendar.getInstance();
        // 统一取当日 12:00，避免沿用「当前系统时刻」导致边界日换算结果随调用时刻漂移
        calendar.set(year, month - 1, day, 12, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return getLunarDateString(calendar);
    }

    /**
     * 根据指定的公历日期，计算并返回对应的农历日期字符串。
     *
     * @param cal Calendar对象，包含指定的公历日期
     * @return 农历日期字符串，格式为“农历干支年月日”，例如“农历甲子年十月初一”
     */
    public static String getLunarDateString(Calendar cal) {

        int leapMonth = 0;

        SimpleDateFormat chineseDateFormat = new SimpleDateFormat("yyyy-MM-dd");

        // 方法局部变量（原为 static 字段，见类首「并发修复」说明）
        int lunarYear = 0;
        int lunarMonth = 0;
        int lunarDay = 0;
        boolean leapFlag = false;

        try {
            Date baseDate = chineseDateFormat.parse("1900-1-31");

            // 计算公历日期与农历基准日期的天数差
            int offset = (int) ((cal.getTime().getTime() - baseDate.getTime()) / 86400000L);

            // 用offset减去每农历年的天数 ，计算当天是农历第几天 ，i最终结果是农历的年份 ， offset是当年的第几天
            int iYear, daysOfYear = 0;

            // 计算农历年份
            for (iYear = 1900; iYear < 2050 && offset > 0; iYear++) {

                // 获取当前年的农历总天数
                daysOfYear = yearDays(iYear);

                // 减去当前年的农历总天数
                offset -= daysOfYear;
            }
            if (offset < 0) {

                // 如果 offset 小于 0，加回当前年的农历总天数
                offset += daysOfYear;
                iYear--;
            }
            // 农历年份
            lunarYear = iYear;

            // 数据表（长度 150，仅覆盖 1900 ~ 2049）之外直接给出业务语义异常，不再让数组越界冒泡
            if (lunarYear < LUNAR_TABLE_MIN_YEAR || lunarYear > LUNAR_TABLE_MAX_YEAR) {
                throw new IllegalArgumentException("日期超出农历数据表范围[1900-01-31 ~ 2050-01-22]::"
                        + chineseDateFormat.format(cal.getTime()));
            }

            // 获取当前年的闰月
            leapMonth = leapMonth(iYear);
            // 默认当前月份不是闰月
            leapFlag = false;

            // 用当年的天数offset,逐个减去每月（农历）的天数，求出当天是本月的第几天
            int iMonth, daysOfMonth = 0;
            for (iMonth = 1; iMonth < 13 && offset > 0; iMonth++) {
                // 如果有闰月，并且当前月是闰月，并且之前没有设置闰月标志
                if (leapMonth > 0 && iMonth == (leapMonth + 1) && !leapFlag) {

                    // 月份减一，表示当前月是闰月
                    --iMonth;

                    // 设置闰月标志为 true
                    leapFlag = true;

                    // 获取闰月的天数
                    daysOfMonth = leapDays(lunarYear);
                } else {

                    // 获取当前月份的天数
                    daysOfMonth = monthDays(lunarYear, iMonth);
                }

                // 减去当前月份的天数
                offset -= daysOfMonth;

                // 解除闰月
                if (leapFlag && iMonth == (leapMonth + 1)) {
                    leapFlag = false;
                }
            }
            // offset为0时，并且刚才计算的月份是闰月，要校正
            if (offset == 0 && leapMonth > 0 && iMonth == leapMonth + 1) {
                if (leapFlag) {
                    leapFlag = false;
                } else {
                    leapFlag = true;
                    --iMonth;
                }
            }
            // offset小于0时，也要校正
            if (offset < 0) {

                offset += daysOfMonth;
                --iMonth;
            }
            lunarMonth = iMonth;
            lunarDay = offset + 1;
        } catch (ParseException e) {

            e.printStackTrace();
        }
        return cyclical(lunarYear) + ":" + CHINESE_NUMBER[lunarMonth - 1] + ":" + getChinaDayString(lunarDay);
    }

    public static String getChinaDayString(int day) {
        int n = day % 10 == 0 ? 9 : day % 10 - 1;
        if (day > 30) {
            return "";
        }
        if (day == 10) {
            return "初十";
        } else {
            return CHINESE_TEN[day / 10] + CHINESE_NUMBER[n];
        }
    }


    /**
     * 获取农历 y 年的总天数
     */
    private static int yearDays(int y) {
        if (!inTableRange(y)) return 0;
        int i, sum = 348;
        for (i = 0x8000; i > 0x8; i >>= 1) {
            if ((LUNAR_INFO[y - 1900] & i) != 0) {
                sum += 1;
            }
        }
        return (sum + leapDays(y));
    }


    /**
     * 获取农历 y 年闰月的天数
     */
    private static int leapDays(int y) {
        if (!inTableRange(y)) return 0;
        if (leapMonth(y) != 0) {
            if ((LUNAR_INFO[y - 1900] & 0x10000) != 0) {
                return 30;
            } else {
                return 29;
            }
        } else {
            return 0;
        }
    }


    /**
     * 获取农历 y 年闰哪个月 1-12 , 没闰传回 0
     */
    private static int leapMonth(int y) {
        if (!inTableRange(y)) return 0;
        return (int) (LUNAR_INFO[y - 1900] & 0xf);
    }


    /**
     * 获取农历 y 年m月的总天数
     */
    private static int monthDays(int y, int m) {
        if (!inTableRange(y) || m < 1 || m > 12) return 29;
        if ((LUNAR_INFO[y - 1900] & (0x10000 >> m)) == 0) {
            return 29;
        } else {
            return 30;
        }
    }

    /**
     * 获取月日的 offset 传回干支, 0{甲子}
     */
    private static String cyclicalm(int num) {
        return (Gan[num % 10] + Zhi[num % 12]);
    }


    /**
     * 获取offset 传回干支, 0 {甲子}
     */
    public static String cyclical(int lunarYear) {
        int num = lunarYear - 1900 + 36;
        return (cyclicalm(num));
    }

    public static void main(String[] args) throws ParseException {

        // 拿到当天的阳历转为农历
        Calendar today = Calendar.getInstance();
        // System.out.println(getLunarDateString(today));

        // 拿到指定的阳历日期转为农历
        // System.out.println(getLunarDateString(1989, 6, 2));
    }

}
