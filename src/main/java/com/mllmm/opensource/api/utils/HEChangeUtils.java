package com.mllmm.opensource.api.utils;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.mllmm.opensource.api.psa.solarTerm.model.YmdHmsToDigitPo;
import com.mllmm.opensource.api.psa.solarTerm.utils.ConsQ;
import com.mllmm.opensource.api.psa.solarTerm.utils.arrange.model.SolarTermLunarHEResult;
import com.nlf.calendar.Lunar;
import lombok.extern.slf4j.Slf4j;

/**
 * 干支转换工具类
 *
 * @author mango
 * {@code @date} 2025/4/22 10:33
 */
@Slf4j
public class HEChangeUtils {

    /**
     * 0
     */
    private static final int ZERO = 0;

    /**
     * 1
     */
    private static final int ONE = 1;

    /**
     * 2
     */
    private static final int TWO = 2;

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

    public static void main(String[] args) {

        try {
            SolarTermLunarHEResult qmLunarHEResult = generateHE("1989-06-02 16:20:00");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 将日期信息转换为天干地支等信息
     */
    public static SolarTermLunarHEResult generateHE(String date) throws Exception {

        SolarTermLunarHEResult qmLunarHEResult = new SolarTermLunarHEResult();

        // 将年月日时分秒转换为数字
        YmdHmsToDigitPo ymdHmsToDigitPo = changeYmdHmsToDigit(date);

        // 数字年
        int yearOfDigit = ymdHmsToDigitPo.getDigitYear();

        // 数字月
        int monthOfDigit = ymdHmsToDigitPo.getDigitMonth();

        // 数字日
        int dayOfDigit = ymdHmsToDigitPo.getDigitDay();

        // 数字时
        int hourOfDigit = ymdHmsToDigitPo.getDigitHour();

        // 数字分
        int minuteOfDigit = ymdHmsToDigitPo.getDigitMinute();

        // 数字秒
        int secondOfDigit = ymdHmsToDigitPo.getDigitSecond();

        // 数字年月日
        int ymdOfDigit = ymdHmsToDigitPo.getIntegerParseYmd();


        /* 将阳历 年月日 转换为农历年月日（数字） 其中年为干支 并排列农历信息 */
        String lunarYmd = LunarUtil.getLunarDateString(yearOfDigit, monthOfDigit, dayOfDigit);
        log.info("并排列农历信息::{}", lunarYmd);

        String[] splitLunarYmd = lunarYmd.split(GlobalCons.SPLIT_SPACE);

        // 农历年
        String yearLunarStr = splitLunarYmd[0];

        // 农历年 干支
        String yearOfLunarHE = splitLunarYmd[1];

        // 农历月
        String monthOfLunar = splitLunarYmd[2];

        // 农历日
        String dayOfLunar = splitLunarYmd[3];

        // 农历月转数字
        Integer monthLunarDigit = GlobalChangeUtils.getIntegerByChinese(monthOfLunar);
        qmLunarHEResult.setLunarMonth(monthLunarDigit + ConsQ.NULL_STR);

        // 农历日转数字
        Integer dayLunarDigit = GlobalChangeUtils.getIntegerByChinese(dayOfLunar);
        qmLunarHEResult.setLunarDay(dayLunarDigit + ConsQ.NULL_STR);

        // 打印日志
        log.info("农历::" + yearOfDigit + "/" + monthLunarDigit + "/" + dayOfLunar);

        // 农历干支信息转换结果
        Lunar resultInfo = new Lunar(Integer.parseInt(yearLunarStr), monthLunarDigit, dayLunarDigit, hourOfDigit, minuteOfDigit, secondOfDigit);

        // 年干支
        String yearInGanZhi = resultInfo.getYearInGanZhi();
        qmLunarHEResult.setYearHE(yearInGanZhi);

        // 月干支
        String monthInGanZhi = resultInfo.getMonthInGanZhi();
        qmLunarHEResult.setMonthHE(monthInGanZhi);

        // 日干支
        String dayInGanZhi = resultInfo.getDayInGanZhi();
        qmLunarHEResult.setDayHE(dayInGanZhi);

        // 时干支
        String timeInGanZhi = resultInfo.getTimeInGanZhi();
        qmLunarHEResult.setHourHE(timeInGanZhi);

        log.info("四柱干支::year::" + yearInGanZhi + "::month::" + monthInGanZhi + "::day::" + dayInGanZhi + "::hour::" + timeInGanZhi);


        // 获取时间的地支位
        String hourE = timeInGanZhi.substring(ONE);

        // 组装农历日期（年月日时）
        String lunarDate = yearOfLunarHE + ConsQ.YEAR_CN + monthOfLunar + ConsQ.MONTH_CN + dayOfLunar + ConsQ.DAY_CN + hourE + ConsQ.HOUR_CN;
        qmLunarHEResult.setLunarDate(lunarDate);

        // 生肖
        String zodiac = resultInfo.getYearShengXiao();
        qmLunarHEResult.setZodiac(zodiac);

        // 获取值年空亡 （年旬空）
        String yearXK = resultInfo.getYearXunKongByLiChun();
        qmLunarHEResult.setYearXK(yearXK);

        // 当前月太岁位
        String taiSuiMonthPosition = resultInfo.getMonthPositionTaiSui();
        qmLunarHEResult.setTaiSuiMonthPosition(taiSuiMonthPosition);

        // 当前日太岁位
        String taiSuiDayPosition = resultInfo.getDayPositionTaiSui();
        qmLunarHEResult.setTaiSuiDayPosition(taiSuiDayPosition);

        // 当前年太岁位
        String yearPositionTaiSui = resultInfo.getYearPositionTaiSui();
        qmLunarHEResult.setYearPositionTaiSui(yearPositionTaiSui);

        // 当前日纳音
        String dayNaYin = resultInfo.getDayNaYin();
        qmLunarHEResult.setDayNaYin(dayNaYin);

        // 月纳音
        String monthNaYin = resultInfo.getMonthNaYin();
        qmLunarHEResult.setMonthNaYin(monthNaYin);

        // 年纳音
        String yearNaYin = resultInfo.getYearNaYin();
        qmLunarHEResult.setYearNaYin(yearNaYin);

        // 生肖
        qmLunarHEResult.setZodiac(zodiac);

        log.info("转换结果::{}", qmLunarHEResult);

        return qmLunarHEResult;
    }


    /**
     * 将年月日时分秒转换为数字
     */
    private static YmdHmsToDigitPo changeYmdHmsToDigit(String date) {

        YmdHmsToDigitPo digitPo = new YmdHmsToDigitPo();

        DateTime parse = DateUtil.parse(date, DatePattern.NORM_DATETIME_PATTERN);

        // 阳历年月日
        String strYlYmd = DateUtil.format(parse, YMD_FORMAT);

        // 将阳历年月日转换为整数
        String strYlYmdReplace = strYlYmd.replace(YMD_SPLIT, ConsQ.NULL_STR);
        int integerParseYmd = Integer.parseInt(strYlYmdReplace);

        // 阳历时分秒
        String strYlHms = DateUtil.format(parse, HMS_FORMAT);

        // 分割阳历年月日
        String[] splitYlYmd = strYlYmd.split(YMD_SPLIT);
        int digitYear = Integer.parseInt(splitYlYmd[ZERO]);
        int digitMonth = Integer.parseInt(splitYlYmd[ONE]);
        int digitDay = Integer.parseInt(splitYlYmd[TWO]);
        digitPo.setDigitYear(digitYear);
        digitPo.setDigitMonth(digitMonth);
        digitPo.setDigitDay(digitDay);

        // 分割阳历时分秒
        String[] splitYlHms = strYlHms.split(HMS_SPLIT);
        int digitHour = Integer.parseInt(splitYlHms[ZERO]);
        int digitMinutes = Integer.parseInt(splitYlHms[ONE]);
        int digitSeconds = Integer.parseInt(splitYlHms[TWO]);
        digitPo.setDigitHour(digitHour);
        digitPo.setDigitMinute(digitMinutes);
        digitPo.setDigitSecond(digitSeconds);
        digitPo.setIntegerParseYmd(integerParseYmd);

        return digitPo;
    }
}
