package com.mllmm.opensource.api.utils;

import cn.hutool.core.date.ChineseDate;
import com.nlf.calendar.Lunar;
import com.nlf.calendar.Solar;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;

import static com.mllmm.opensource.api.utils.GlobalCons.SPLIT_SPACE;

/**
 * 农历工具类
 *
 * @author mango
 * {@code @date} 2024/6/26 8:45
 */
public class LunarUtil {

    // ------------------------------------------------------------------
    // 【并发修复】原实现把「农历年 / 农历月 / 农历日 / 闰月标记」放在类的 static 字段里，
    // 方法内先赋值、再在返回语句里读取，等于把局部变量做成了全局变量。
    // 并发调用时后进入的线程会覆盖前一线程的中间结果，导致农历日期错乱
    // （实测表现：并发下同一入参返回不同命盘、四柱/命宫/整宫全错）。
    // 现改为 computeLunar 内部的方法局部变量，算法与输出格式完全不变。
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

    // ------------------------------------------------------------------
    // 【范围兜底】LUNAR_INFO 表长 150，仅覆盖农历 1900 ~ 2049 年，且算法以
    // 「1900-01-31（农历 1900 年正月初一）」为基准日。原实现在此范围之外会直接
    // 访问 lunarInfo[-1] / lunarInfo[150]，抛 ArrayIndexOutOfBoundsException，
    // 越界文案（Index -1 out of bounds for length 150）被控制器原样下发到前端。
    // 现在：
    //   1) 表访问方法一律做索引防御，绝不抛数组越界；
    //   2) 阳历日期早于基准日、或推算出的农历年超出表覆盖范围时，改用 6tail lunar
    //      库（项目既有依赖）兜底换算，输出格式与本类完全一致；
    //   3) 超出对外承诺区间（1900-01-01 ~ 2100-12-31）时抛出带业务语义的异常。
    // ------------------------------------------------------------------

    /**
     * 农历数据表基准日（农历 1900 年正月初一）
     */
    private static final LocalDate TABLE_BASE_DATE = LocalDate.of(1900, 1, 31);

    /**
     * 农历数据表覆盖的最小年份
     */
    private static final int TABLE_MIN_YEAR = 1900;

    /**
     * 农历数据表覆盖的最大年份
     */
    private static final int TABLE_MAX_YEAR = 2049;

    /**
     * 对外承诺支持的最小阳历年份
     */
    public static final int SUPPORT_MIN_YEAR = 1900;

    /**
     * 对外承诺支持的最大阳历年份
     */
    public static final int SUPPORT_MAX_YEAR = 2100;

    public static String getLunarDateString(int year, int month, int day) {
        Calendar calendar = Calendar.getInstance();
        // 统一取当日 12:00，避免沿用「当前系统时刻」导致边界日换算结果随调用时刻漂移
        calendar.set(year, month - 1, day, 12, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        String lunarDateString = getLunarDateString(calendar);
        return lunarDateString;
    }

    /**
     * 根据指定的公历日期，计算并返回对应的农历日期字符串。
     *
     * @param cal Calendar对象，包含指定的公历日期
     * @return 农历日期字符串，格式为“农历干支年月日”，例如“农历甲子年十月初一”
     */
    public static String getLunarDateString(Calendar cal) {

        SimpleDateFormat chineseDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String solarDateText = chineseDateFormat.format(cal.getTime());

        /* 范围守护：超出对外承诺区间时抛出带业务语义的异常，不再让数组越界冒泡 */
        int solarYear = cal.get(Calendar.YEAR);
        if (solarYear < SUPPORT_MIN_YEAR || solarYear > SUPPORT_MAX_YEAR) {
            throw new IllegalArgumentException(
                    "日期超出农历数据支持范围[" + SUPPORT_MIN_YEAR + "-01-01 ~ " + SUPPORT_MAX_YEAR + "-12-31]::"
                            + solarDateText);
        }

        /* 早于农历表基准日（1900-01-31）的日期表无法表达，改用 lunar 库兜底换算 */
        if (LocalDate.of(solarYear, cal.get(Calendar.MONTH) + 1, cal.get(Calendar.DAY_OF_MONTH))
                .isBefore(TABLE_BASE_DATE)) {
            return lunarJavaFallback(cal);
        }

        int leapMonth = 0;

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

            // 推算结果超出数据表覆盖范围（如 2050-01-23 之后）时改用 lunar 库兜底换算
            if (lunarYear > TABLE_MAX_YEAR) {
                return lunarJavaFallback(cal);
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
        // 逐月推算未收敛（农历月非 1~12）说明该日期落在数据表边界异常区，交给 lunar 库兜底
        if (lunarMonth < 1 || lunarMonth > 12) {
            return lunarJavaFallback(cal);
        }
        return lunarYear + SPLIT_SPACE + cyclical(lunarYear) + SPLIT_SPACE + CHINESE_NUMBER[lunarMonth - 1] + SPLIT_SPACE + getChinaDayString(lunarDay);
    }

    /**
     * 用 6tail lunar 库换算农历（自研 {@link #LUNAR_INFO} 表覆盖范围之外的兜底路径）。
     *
     * <p>输出格式与自研表完全一致：{@code 农历年 年干支 汉字月 汉字日}，分隔符 {@code SPLIT_SPACE}，
     * 其中月沿用 {@link #CHINESE_NUMBER}（一 ~ 十二）、日沿用 {@link #getChinaDayString}，
     * 保证下游 {@code GlobalChangeUtils.getIntegerByChinese} 可正常解析。</p>
     *
     * @param cal 阳历日期（含时分秒）
     * @return 与自研表同格式的农历日期字符串
     */
    private static String lunarJavaFallback(Calendar cal) {

        int hour = cal.get(Calendar.HOUR_OF_DAY);
        int minute = cal.get(Calendar.MINUTE);
        int second = cal.get(Calendar.SECOND);

        Lunar lunar = new Solar(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                cal.get(Calendar.DAY_OF_MONTH), hour, minute, second).getLunar();

        // 闰月在该库中以负数月表示，本类输出不带闰月标记，故取绝对值
        int month = Math.abs(lunar.getMonth());

        return lunar.getYear() + SPLIT_SPACE + lunar.getYearInGanZhi() + SPLIT_SPACE
                + CHINESE_NUMBER[month - 1] + SPLIT_SPACE + getChinaDayString(lunar.getDay());
    }

    /**
     * 判断年份是否落在自研农历数据表覆盖范围内
     */
    private static boolean inTableRange(int y) {
        return y >= TABLE_MIN_YEAR && y <= TABLE_MAX_YEAR;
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
     * 判断当前月份是否为润月
     *
     * <p>主路径沿用 hutool {@link ChineseDate}（在售口径不变）。hutool 的农历表长度仅 200
     * （覆盖 1900 ~ 2099），2100-01-01 及以后的日期会在 {@code LunarInfo.getCode} 抛
     * {@code ArrayIndexOutOfBoundsException: Index 200 out of bounds for length 200}，
     * 故此处增加兜底：改用 6tail lunar 库判定（{@code getMonth()} 为负数即闰月）。</p>
     */
    public static String isLeapMonth(String selectDate) {

        Date date = DateUtils.dateTime(GlobalCons.YYYY_MM_DD_HH_MM_SS, selectDate);

        boolean leapMonth;

        try {

            // 获取当前农历日期
            ChineseDate chineseDate = new ChineseDate(date);

            // 判断当前月份是否为闰月
            leapMonth = chineseDate.isLeapMonth();

        } catch (Exception e) {

            // hutool 农历表范围之外（2100 年及以后）→ 用 6tail lunar 库兜底
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);

            Lunar lunar = new Solar(calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH) + 1,
                    calendar.get(Calendar.DAY_OF_MONTH), calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE), calendar.get(Calendar.SECOND)).getLunar();

            leapMonth = lunar.getMonth() < 0;
        }

        return leapMonth ? GlobalCons.YES : GlobalCons.NEGATE;
    }

    /**
     * 获取offset 传回干支, 0 {甲子}
     *
     * @param lunarYear 农历年（如 1990）
     */
    private static String cyclical(int lunarYear) {
        int num = lunarYear - 1900 + 36;
        return (cyclicalm(num));
    }


    public static void main(String[] args) throws ParseException {

        // 拿到当天的阳历转为农历
        Calendar today = Calendar.getInstance();

        System.out.println(getLunarDateString(today));

        // 拿到指定的阳历日期转为农历
        System.out.println(getLunarDateString(1989, 6, 2));
    }


}
