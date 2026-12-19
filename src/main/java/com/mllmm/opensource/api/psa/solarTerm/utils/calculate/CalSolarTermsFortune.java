package com.mllmm.opensource.api.psa.solarTerm.utils.calculate;

import java.util.ArrayList;
import java.util.List;

/**
 * 计算节气大运
 *
 * @author mango
 * {@code @date} 2025/7/17 8:38
 */
public class CalSolarTermsFortune {


    public static void main(String[] args) {

        List<String> calculateResult = calculate("乙卯", false, 8);

        System.out.println(calculateResult);
    }


    /**
     * 六十甲子表
     */
    private static final String[] CYCLE_60_TABLE = {"甲子", "乙丑", "丙寅", "丁卯", "戊辰", "己巳", "庚午", "辛未", "壬申", "癸酉", "甲戌", "乙亥", "丙子", "丁丑", "戊寅", "己卯", "庚辰", "辛巳", "壬午", "癸未", "甲申", "乙酉", "丙戌", "丁亥", "戊子", "己丑", "庚寅", "辛卯", "壬辰", "癸巳", "甲午", "乙未", "丙申", "丁酉", "戊戌", "己亥", "庚子", "辛丑", "壬寅", "癸卯", "甲辰", "乙巳", "丙午", "丁未", "戊申", "己酉", "庚戌", "辛亥", "壬子", "癸丑", "甲寅", "乙卯", "丙辰", "丁巳", "戊午", "己未", "庚申", "辛酉", "壬戌", "癸亥"};

    /**
     * 计算大运排布
     *
     * @param monthHE     月干支
     * @param isClockwise true顺排 false逆排
     * @param steps       步数
     */
    public static List<String> calculate(String monthHE, boolean isClockwise, int steps) {

        List<String> result = new ArrayList<>();

        // 找到月柱在六十甲子表中的位置
        int currentIndex = findCycle60Index(monthHE);

        // 出现找不到直接抛出异常
        if (currentIndex == -1) {

            throw new IllegalArgumentException("无效的月柱::" + monthHE);
        }

        // 根据顺逆规则排大运
        for (int i = 0; i < steps; i++) {

            // 计算下一步大运索引
            currentIndex = getNextIndex(currentIndex, isClockwise);

            result.add(CYCLE_60_TABLE[currentIndex]);
        }

        return result;
    }


    /**
     * 查找干支在六十甲子表中的索引
     */
    private static int findCycle60Index(String HE) {
        for (int i = 0; i < CYCLE_60_TABLE.length; i++) {

            if (CYCLE_60_TABLE[i].equals(HE)) {

                return i;
            }
        }
        return -1;
    }

    /**
     * 获取下一个大运索引（处理循环）
     */
    private static int getNextIndex(int current, boolean isClockwise) {

        if (isClockwise) {
            // 顺排索引+1 到末尾循环到开头
            return (current + 1) % CYCLE_60_TABLE.length;

        } else {
            // 逆排索引-1 到开头循环到末尾
            return (current - 1 + CYCLE_60_TABLE.length) % CYCLE_60_TABLE.length;
        }
    }
}
