package com.mllmm.opensource.api.psa.solarTerm.utils;

import com.mllmm.opensource.api.psa.solarTerm.utils.calculate.CalSolarTermsFortune;
import com.mllmm.opensource.api.utils.GlobalCons;
import lombok.extern.slf4j.Slf4j;

import java.util.*;

/**
 * 奇门遁甲转换工具类
 *
 * @author mango
 * {@code @date} 2025/3/20 8:31
 */
@Slf4j
public class SolarTermChangeUtil {

    /**
     * 根据地支取八个后天卦象
     */
    public static String heavenlyStemsYinYang(String heavenlyStems) {

        switch (heavenlyStems) {
            // （甲丙戊庚壬） 属阳
            case ConsQ.JIA:
            case ConsQ.BING:
            case ConsQ.WU:
            case ConsQ.GENG:
            case ConsQ.REN:
                return ConsQ.YANG;

            // （乙丁己辛癸） 属阴
            case ConsQ.YI:
            case ConsQ.DING:
            case ConsQ.JI:
            case ConsQ.XIN:
            case ConsQ.GUI:
                return ConsQ.YIN;
        }

        return ConsQ.NULL_STR;
    }

    /**
     * 根据性别取阴阳
     */
    public static String sexYinYang(String sex) {

        // 男
        if (sex.equals(ConsQ.MALE)) {
            // 阳
            return ConsQ.YANG;

        } else {
            // 阴
            return ConsQ.YIN;
        }
    }

    /**
     * 获取节气大运
     */
    public static List<String> getSolarTermsFortune(boolean isClockwise, String monthHE) {

        List<String> calculateResult = CalSolarTermsFortune.calculate(monthHE, isClockwise, 8);

        log.info("节气大运集合排列结果::{}", calculateResult);

        return calculateResult;
    }
}
