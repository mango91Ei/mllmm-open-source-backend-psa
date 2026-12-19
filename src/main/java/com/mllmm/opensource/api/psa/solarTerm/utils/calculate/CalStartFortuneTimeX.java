package com.mllmm.opensource.api.psa.solarTerm.utils.calculate;

import com.mllmm.opensource.api.psa.solarTerm.model.arrange.FortuneInfos;
import com.mllmm.opensource.api.psa.solarTerm.model.YmdHmsToDigitPo;
import com.mllmm.opensource.api.utils.GlobalChangeUtils;
import com.mllmm.opensource.api.utils.GlobalCons;
import com.mllmm.opensource.api.utils.LunarUtil;
import com.nlf.calendar.JieQi;
import com.nlf.calendar.Lunar;
import com.nlf.calendar.Solar;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

import static com.mllmm.opensource.api.psa.solarTerm.utils.ConsQ.*;

/**
 * 计算起运时间
 *
 * @author mango
 * {@code @date} 2025/7/17 14:02
 */
@Slf4j
public class CalStartFortuneTimeX {

    public static void main(String[] args) {

        FortuneInfos calculate = calculate(false, "1995-01-10 18:22:00");
        System.out.println(calculate);
    }


    /**
     * 3天1年，1天4个月，1小时5天，1分2小时，1秒2分
     */
    public static FortuneInfos calculate(boolean isClockwise, String date) {
        FortuneInfos fortuneInfos = new FortuneInfos();

        /* 1.将阳历年月日转换为数字 年月日 时分秒 年月日组合 */
        YmdHmsToDigitPo ymdHmsToDigitPo = GlobalChangeUtils.changeYmdHmsToDigit(date);

        // 阳历年转数字
        int yearDigit = ymdHmsToDigitPo.getDigitYear();
        int tempYearDigit = yearDigit;
        // 阳历月转数字
        int monthDigit = ymdHmsToDigitPo.getDigitMonth();
        // 阳历日转数字
        int dayDigit = ymdHmsToDigitPo.getDigitDay();

        Integer digitHour = ymdHmsToDigitPo.getDigitHour();
        Integer digitMinute = ymdHmsToDigitPo.getDigitMinute();
        Integer digitSecond = ymdHmsToDigitPo.getDigitSecond();
        LocalTime start_hms = LocalTime.of(digitHour, digitMinute, digitSecond);
        LocalTime end_hms = LocalTime.of(23, 59, 59);
        // 计算起排开始时间
        LocalDate startDate = LocalDate.of(yearDigit, monthDigit, dayDigit);

        /* 2.将阳历 年月日 转换为农历年月日（数字） 其中年为干支 并排列农历信息 */
        String lunarYmd = LunarUtil.getLunarDateString(yearDigit, monthDigit, dayDigit);
        log.info("并排列农历信息::{}", lunarYmd);

        String[] splitLunarYmd = lunarYmd.split(GlobalCons.SPLIT_SPACE);

        // 农历年
        String lunarYear = splitLunarYmd[DIGIT_0];
        // 农历月
        String lunarMonth = splitLunarYmd[DIGIT_2];
        // 农历日
        String lunarDay = splitLunarYmd[DIGIT_3];

        yearDigit = Integer.parseInt(lunarYear);

        String leapMonth = LunarUtil.isLeapMonth(date);

        /* 3.将农历月日转为农历数字月日 */
        // 农历月数字
        int lunarMonthDigit = GlobalChangeUtils.getIntegerByChinese(lunarMonth);

        // 农历日数字
        int lunarDayDigit = GlobalChangeUtils.getIntegerByChinese(lunarDay);

        log.info("农历数字::" + yearDigit + "/" + lunarMonthDigit + "/" + lunarDayDigit);

        /* 4.排列农历信息 */
        // 当前年
        Lunar lunarCurrentYear;
        if (leapMonth != null && leapMonth.equals("是")) {
            lunarCurrentYear = new Lunar(yearDigit, -lunarMonthDigit, lunarDayDigit);
        } else {
            lunarCurrentYear = new Lunar(yearDigit, lunarMonthDigit, lunarDayDigit);
        }

        LocalDate endDate = getLocalDate(isClockwise, lunarCurrentYear);

        int intervalsDays = 0;
        if (isClockwise) {
            // 取两个日期相减的绝对值
            intervalsDays = Math.toIntExact(Math.abs(calculateDaysBetween(startDate, endDate)));
        } else {
            intervalsDays = Math.toIntExact(Math.abs(calculateDaysBetween(endDate, startDate)));
        }

        if (intervalsDays >= 1) {
            intervalsDays = intervalsDays - 1;
        }

        log.info("组装结果::{}", intervalsDays);

        /* 8.计算起运年 */

        Duration duration = Duration.between(start_hms, end_hms);
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;

        // 起运月用小时计算
        Map<String, Integer> mapCalHour = calHour(hours);

        // 起运日用分钟计算
        Map<String, Integer> mapCalMunit = calMunit(minutes);

        // 起运年
        Integer fortuneYear = calculateFortuneYear(intervalsDays);

        // 起运月
        Integer fortuneMonth = calculateFortuneMonth(intervalsDays);

        Map<String, Integer> map = calFortuneTime(fortuneYear, fortuneMonth, mapCalHour, mapCalMunit);

        fortuneInfos.set起运信息("出生后 " + map.get("年") + " 年 " + map.get("月") + " 月 " + map.get("日") + " 日八字起运");

        JieQi nextJie = lunarCurrentYear.getNextJie();
        log.info("后节气::{}", nextJie.getName());
        JieQi prevJie = lunarCurrentYear.getPrevJie();
        log.info("前节气::{}", prevJie.getName());

        String preSolarTerms = prevJie.getName();
        String nextSolarTerms = nextJie.getName();

        fortuneInfos.set前节气(preSolarTerms);
        fortuneInfos.set后节气(nextSolarTerms);
        fortuneInfos.set节气区间(preSolarTerms + " ~ " + nextSolarTerms);


        // 计算起运年（出生年+起运年）
        String startYear = tempYearDigit + map.get("年") + "";

        fortuneInfos.set起运年(startYear);
        fortuneInfos.set起运时间(map.get("年") + NULL_STR);

        return fortuneInfos;
    }

    /**
     * 转换起运时间
     */
    private static Map<String, Integer> calFortuneTime(Integer fortuneYear, Integer fortuneMonth, Map<String, Integer> mapCalHour, Map<String, Integer> mapCalMunit) {

        Map<String, Integer> map = new HashMap<>();

        // 安全获取 map 值，防止 NPE
        Integer mapCalHourMonth = mapCalHour.getOrDefault("月", 0);
        Integer mapCalHourDay = mapCalHour.getOrDefault("日", 0);
        Integer mapCalMunitDay = mapCalMunit.getOrDefault("日", 0);

        /* 计算天 */
        int tempDay = mapCalHourDay + mapCalMunitDay;

        // 使用整除和取模简化逻辑
        int extraMonthsFromDays = tempDay / 30;
        int finalDay = tempDay % 30;

        mapCalHourMonth += extraMonthsFromDays;

        /* 计算月 */
        int tempMonth = mapCalHourMonth + fortuneMonth;

        // 同样使用整除和取模简化年份进位逻辑
        int extraYears = tempMonth / 12;
        int finalMonth = tempMonth % 12;

        fortuneYear += extraYears;
        fortuneMonth = finalMonth;

        System.out.println("年::" + fortuneYear + "::月::" + fortuneMonth + "::日::" + finalDay);
        map.put("月", finalMonth);
        map.put("日", finalDay);
        map.put("年", fortuneYear);
        return map;
    }


    private static Map<String, Integer> calMunit(long minutes) {
        Map<String, Integer> map = new HashMap<>();

        if (minutes >= 12 && minutes <= 24) {
            map.put("日", 1);

        } else if (minutes > 24 && minutes <= 36) {
            map.put("日", 2);

        } else if (minutes > 36 && minutes <= 48) {
            map.put("日", 3);

        } else if (minutes > 48 && minutes <= 60) {
            map.put("日", 4);
        }
        return map;
    }


    /**
     * 3天1年，1天4个月，1小时5天，1分2小时，1秒2分
     */
    private static Map<String, Integer> calHour(long hours) {
        Map<String, Integer> map = new HashMap<>();

        int month = 0;
        int day = 0;

        if (hours < 6) {
            day = (int) (hours * 5);
        } else if (hours <= 11) {
            month = 1;
            day = (int) ((hours - 6) * 5);
        } else if (hours <= 17) {
            month = 2;
            day = (int) ((hours - 12) * 5);
        } else if (hours <= 23) {
            month = 3;
            day = (int) ((hours - 18) * 5);
        }
        // 如果 hours > 23，month 和 day 保持默认值 0

        map.put("月", month);
        map.put("日", day);

        return map;
    }


    private static LocalDate getLocalDate(boolean isClockwise, Lunar lunarCurrentYear) {
        LocalDate endDate;

        if (isClockwise) {
            JieQi nextJieQi = lunarCurrentYear.getNextJie();

            Solar solar = nextJieQi.getSolar();

            int year = solar.getYear();
            int month = solar.getMonth();
            int day = solar.getDay();

            endDate = LocalDate.of(year, month, day);


        } else {
            JieQi nextJieQi = lunarCurrentYear.getPrevJie();
            Solar solar = nextJieQi.getSolar();

            int year = solar.getYear();
            int month = solar.getMonth();
            int day = solar.getDay();
            endDate = LocalDate.of(year, month, day);
        }
        return endDate;
    }


    /**
     * 计算起运时间 年
     *
     * @param intervalDay 间隔日集合
     */
    protected static Integer calculateFortuneYear(Integer intervalDay) {

        // 特殊值处理
        switch (intervalDay) {
            case 1:
            case 2:
                return 0;
            case 3:
                return 1;
        }

        // 相除取整数
        return Math.round((float) intervalDay / 3);
    }

    /**
     * 计算起运时间 月
     *
     * @param intervalDay 间隔日
     */
    protected static Integer calculateFortuneMonth(Integer intervalDay) {

        // 处理边界条件
        if (intervalDay <= 0) {
            return 0;
        }

        // 特殊值处理
        switch (intervalDay) {
            case 1:
                return 4;
            case 2:
                return 8;
        }

        // 余数计算
        int reminder = intervalDay % 3;

        // 判断余数
        if (reminder == 0) {
            return 0;
        }

        return reminder * 4;
    }


    /**
     * 计算两个日期之间的天数
     */
    public static long calculateDaysBetween(LocalDate startDate, LocalDate endDate) {
        return ChronoUnit.DAYS.between(startDate, endDate);
    }
}
