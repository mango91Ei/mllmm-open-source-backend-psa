package com.mllmm.opensource.api.psa.utils.cal;


import java.util.*;
import java.util.stream.Collectors;

import static com.mllmm.opensource.api.psa.utils.PsaCons.NULL_STR;

/**
 * @author mango
 * {@code @date} 2025/7/25 15:53
 */
public class Gua8Cal {

    /**
     * 先天卦
     */
    public static final String INNATE_GUA_64 = "先天卦";

    /**
     * 后天卦
     */
    public static final String POSTNATAL_GUA_64 = "后天卦";

    public static void main(String[] args) {
        Map<String, String> map = calDigitByHE("丙寅", "丁酉", "乙亥", "甲申", 1986, "男", "阳男");


        System.out.println("先天卦::" + map.get(INNATE_GUA_64));
        System.out.println("后天卦::" + map.get(POSTNATAL_GUA_64));
    }

    /**
     * 获取干支的前缀
     */
    private static String calHePrefix(String str) {
        if (str == null || str.isEmpty()) {
            return NULL_STR;
        }
        return str.substring(0, 1);
    }

    /**
     * 获取干支的后缀
     */
    private static String calHeSuffix(String str) {
        if (str == null || str.isEmpty()) {
            return NULL_STR;
        }
        return str.substring(1, 2);
    }

    /**
     * 根据八字取数
     * <p>
     * （阳命）子寅辰午申戌年生之男女，谓之阳男阳女 (天干法亦可)
     * <p>
     * （阴命）丑卯巳未酉亥年生之男女，谓之阴男阴女 (天干法亦可)
     * <p>
     * 阳男，阴女 （天数在上，地数在下）
     * <p>
     * 阴男，阳女 （天数在下，地数在上）
     */
    public static Map<String, String> calDigitByHE(String yearHE, String monthHE, String dayHE, String hourHE, Integer yearDigit, String gender, String yy) {


        Map<String, String> map = new HashMap<>();

        List<Integer> digitList = new ArrayList<>();

        /* 天干取数 */
        String yearH = calHePrefix(yearHE);
        String monthH = calHePrefix(monthHE);
        String dayH = calHePrefix(dayHE);
        String hourH = calHePrefix(hourHE);

        Integer yearHDigit = calDigitByH(yearH);
        Integer monthHDigit = calDigitByH(monthH);
        Integer dayHDigit = calDigitByH(dayH);
        Integer hourHDigit = calDigitByH(hourH);
        // 存入集合
        digitList.add(yearHDigit);
        digitList.add(monthHDigit);
        digitList.add(dayHDigit);
        digitList.add(hourHDigit);

        /* 地支取数*/
        String yearE = calHeSuffix(yearHE);
        String monthE = calHeSuffix(monthHE);
        String dayE = calHeSuffix(dayHE);
        String hourE = calHeSuffix(hourHE);

        List<Integer> yearEList = calDigitByE(yearE);
        List<Integer> monthEList = calDigitByE(monthE);
        List<Integer> dayEList = calDigitByE(dayE);
        List<Integer> hourEList = calDigitByE(hourE);

        // 存入集合
        digitList.addAll(yearEList);
        digitList.addAll(monthEList);
        digitList.addAll(dayEList);
        digitList.addAll(hourEList);

        /* 取天数 */
        Integer hDigit = calHDigit(digitList);

        /* 取地数*/
        Integer eDigit = calEDigit(digitList);

        // 天数
        Integer gua_01 = calHDigitRemainder(hDigit);

        // 地数
        Integer gua_02 = calEDigitRemainder(eDigit);


        /* 根据天数地数依洛书起卦 */
        StringBuilder gua64 = new StringBuilder();

        // 上卦 下卦
        String prefixGua8, suffixGua8;

        // 是否为顺排天数地数
        boolean isClockwise = "阳男".equals(yy) || "阴女".equals(yy);

        int prefixGua8Digit = isClockwise ? gua_01 : gua_02;
        int suffixGua8Digit = isClockwise ? gua_02 : gua_01;

        // 上卦
        prefixGua8 = (prefixGua8Digit == 5) ? calReminder5(yearDigit, gender, yy) : calGua8(prefixGua8Digit);

        // 下卦
        suffixGua8 = (suffixGua8Digit == 5) ? calReminder5(yearDigit, gender, yy) : calGua8(suffixGua8Digit);

        // 先天八卦
        String innateGua8 = calGua64(gua64.append(prefixGua8).append(suffixGua8).toString());

        // 后天卦
        String postnatalGua8 = calPostnatalGua8(hourE, innateGua8, gender, "1");

        map.put(INNATE_GUA_64, innateGua8);
        map.put(POSTNATAL_GUA_64, postnatalGua8);

        // 计算结果
        return map;
    }

    /**
     * 用先天卦计算后天卦
     *
     * @param flag 1 冬至后夏至前 2 夏至后冬至前
     */
    private static String calPostnatalGua8(String hourE, String innateGua8, String gender, String flag) {

        // 水雷屯
        if (innateGua8.contains("水雷屯")) {
            return CalPostnatalGua.calGuaShuiLeiZhun(hourE);

            // 水天需
        } else if (innateGua8.contains("水天需")) {
            return CalPostnatalGua.calGuaShuiTianXu(hourE);

            // 山水蒙
        } else if (innateGua8.contains("山水蒙")) {
            return CalPostnatalGua.calGuaShanShuiMeng(hourE);

            // 天水讼
        } else if (innateGua8.contains("天水讼")) {
            return CalPostnatalGua.calTianShuiSong(hourE);

            // 地水师
        } else if (innateGua8.contains("地水师")) {
            return CalPostnatalGua.calDiShuiShi(hourE);

            // 水地比
        } else if (innateGua8.contains("水地比")) {
            return CalPostnatalGua.calShuiDiBi(hourE);

            // 风天小畜
        } else if (innateGua8.contains("风天小畜")) {
            return CalPostnatalGua.calFengTianXiaoChu(hourE);

            // 天泽履
        } else if (innateGua8.contains("天泽履")) {
            return CalPostnatalGua.calTianZeLv(hourE);

            // 地天泰
        } else if (innateGua8.contains("地天泰")) {
            return CalPostnatalGua.calDiTianTai(hourE);

            // 天地否
        } else if (innateGua8.contains("天地否")) {
            return CalPostnatalGua.calTianDiPi(hourE);

            // 天火同人
        } else if (innateGua8.contains("天火同人")) {
            return CalPostnatalGua.calTianHuoTongRen(hourE);

            // 火天大有
        } else if (innateGua8.contains("火天大有")) {
            return CalPostnatalGua.calHuoTianDaYou(hourE);

            // 地山谦
        } else if (innateGua8.contains("地山谦")) {
            return CalPostnatalGua.calDiShanQian(hourE);

            // 雷地豫
        } else if (innateGua8.contains("雷地豫")) {
            return CalPostnatalGua.calLeiDiYu(hourE);

            // 泽雷随
        } else if (innateGua8.contains("泽雷随")) {
            return CalPostnatalGua.calZeLeiSui(hourE);

            // 山风蛊
        } else if (innateGua8.contains("山风蛊")) {
            return CalPostnatalGua.calShanFengGu(hourE);

            // 地泽临
        } else if (innateGua8.contains("地泽临")) {
            return CalPostnatalGua.calDiZeLin(hourE);

            // 风地观
        } else if (innateGua8.contains("风地观")) {
            return CalPostnatalGua.calFengDiGuan(hourE);

            // 火雷噬嗑
        } else if (innateGua8.contains("火雷噬嗑")) {
            return CalPostnatalGua.calHuoLeiShiKe(hourE);

            // 山火贲
        } else if (innateGua8.contains("山火贲")) {
            return CalPostnatalGua.calShanHuoBen(hourE);

            // 山地剥
        } else if (innateGua8.contains("山地剥")) {
            return CalPostnatalGua.calShanDiBo(hourE);

            // 地雷复
        } else if (innateGua8.contains("地雷复")) {
            return CalPostnatalGua.calDiLeiFu(hourE);

            // 天雷无妄
        } else if (innateGua8.contains("天雷无妄")) {
            return CalPostnatalGua.calTianLeiWuWang(hourE);

            // 山天大畜
        } else if (innateGua8.contains("山天大畜")) {
            return CalPostnatalGua.calShanTianDaChu(hourE);

            // 山雷颐
        } else if (innateGua8.contains("山雷颐")) {
            return CalPostnatalGua.calShanLeiYi(hourE);

            // 泽风大过
        } else if (innateGua8.contains("泽风大过")) {
            return CalPostnatalGua.calZeFengDaGuo(hourE);

            // 坎为水
        } else if (innateGua8.contains("坎为水")) {
            return CalPostnatalGua.calKanWeiShui(hourE);

            // 离为火
        } else if (innateGua8.contains("离为火")) {
            return CalPostnatalGua.calLiWeiHuo(hourE);

            // 泽山咸
        } else if (innateGua8.contains("泽山咸")) {
            return CalPostnatalGua.calZeShanXian(hourE);

            // 雷风恒
        } else if (innateGua8.contains("雷风恒")) {
            return CalPostnatalGua.calLeiFengHeng(hourE);

            // 天山遁
        } else if (innateGua8.contains("天山遁")) {
            return CalPostnatalGua.calTianShanDun(hourE);

            // 雷天大壮
        } else if (innateGua8.contains("雷天大壮")) {
            return CalPostnatalGua.calLeiTianDaZhuang(hourE);

            // 火地晋
        } else if (innateGua8.contains("火地晋")) {
            return CalPostnatalGua.calHuoDiJin(hourE);

            // 地火明夷
        } else if (innateGua8.contains("地火明夷")) {
            return CalPostnatalGua.calDiHuoMingYi(hourE);

            // 风火家人
        } else if (innateGua8.contains("风火家人")) {
            return CalPostnatalGua.calFengHuoJiaRen(hourE);

            // 火泽睽
        } else if (innateGua8.contains("火泽睽")) {
            return CalPostnatalGua.calHuoZeKui(hourE);

            // 水山蹇
        } else if (innateGua8.contains("水山蹇")) {
            return CalPostnatalGua.calShuiShanJian(hourE);

            // 雷水解
        } else if (innateGua8.contains("雷水解")) {
            return CalPostnatalGua.calLeiShuiJie(hourE);

            // 山泽损
        } else if (innateGua8.contains("山泽损")) {
            return CalPostnatalGua.calShanZeSun(hourE);

            // 风雷益
        } else if (innateGua8.contains("风雷益")) {
            return CalPostnatalGua.calFengLeiYi(hourE);

            // 泽天夬
        } else if (innateGua8.contains("泽天夬")) {
            return CalPostnatalGua.calZeTianGuai(hourE);

            // 天风姤
        } else if (innateGua8.contains("天风姤")) {
            return CalPostnatalGua.calTianFengGou(hourE);

            // 泽地萃
        } else if (innateGua8.contains("泽地萃")) {
            return CalPostnatalGua.calZeDiCui(hourE);

            // 地风升
        } else if (innateGua8.contains("地风升")) {
            return CalPostnatalGua.calDiFengSheng(hourE);

            // 泽水困
        } else if (innateGua8.contains("泽水困")) {
            return CalPostnatalGua.calZeShuiKun(hourE);

            // 水风井
        } else if (innateGua8.contains("水风井")) {
            return CalPostnatalGua.calShuiFengJing(hourE);

            // 泽火革
        } else if (innateGua8.contains("泽火革")) {
            return CalPostnatalGua.calZeHuoGe(hourE);

            // 火风鼎
        } else if (innateGua8.contains("火风鼎")) {
            return CalPostnatalGua.calHuoFengDing(hourE);

            // 震为雷
        } else if (innateGua8.contains("震为雷")) {
            return CalPostnatalGua.calZhenWeiLei(hourE);

            // 艮为山
        } else if (innateGua8.contains("艮为山")) {
            return CalPostnatalGua.calGenWeiShan(hourE);

            // 风山渐
        } else if (innateGua8.contains("风山渐")) {
            return CalPostnatalGua.calShanFengJian(hourE);

            // 雷泽归妹
        } else if (innateGua8.contains("雷泽归妹")) {
            return CalPostnatalGua.calLeiZeGuiMei(hourE);

            // 雷火丰
        } else if (innateGua8.contains("雷火丰")) {
            return CalPostnatalGua.calLeiHuoFeng(hourE);

            // 火山旅
        } else if (innateGua8.contains("火山旅")) {
            return CalPostnatalGua.calHuoShanLv(hourE);

            // 巽为风
        } else if (innateGua8.contains("巽为风")) {
            return CalPostnatalGua.calXunWeiFeng(hourE);

            // 兑为泽
        } else if (innateGua8.contains("兑为泽")) {
            return CalPostnatalGua.calDuiWeiZe(hourE);

            // 风水涣
        } else if (innateGua8.contains("风水涣")) {
            return CalPostnatalGua.calFengShuiHuan(hourE);

            // 水泽节
        } else if (innateGua8.contains("水泽节")) {
            return CalPostnatalGua.calShuiZeJie(hourE);

            // 风泽中孚
        } else if (innateGua8.contains("风泽中孚")) {
            return CalPostnatalGua.calFengZeZhongFu(hourE);

            // 雷山小过
        } else if (innateGua8.contains("雷山小过")) {
            return CalPostnatalGua.calLeiShanXiaoGuo(hourE);

            // 水火既济
        } else if (innateGua8.contains("水火既济")) {
            return CalPostnatalGua.calShuiHuoJiJi(hourE);

            // 火水未济
        } else if (innateGua8.contains("火水未济")) {
            return CalPostnatalGua.calHuoShuiWeiJi(hourE);

            // 乾为天
        } else if (innateGua8.contains("乾为天")) {
            return CalPostnatalGua.calQianWeiTian(hourE, gender, flag);

            // 坤为地
        } else if (innateGua8.contains("坤为地")) {
            return CalPostnatalGua.calKunWeiDi(hourE, gender, flag);
        }

        return NULL_STR;
    }

    /**
     * 天数地数余数为5另计算
     * <p>
     * 上元 民国十二年（1923年）以前六十年内生以前六十年内 男（艮）女（坤）
     * <p>
     * 中元 民国十三年到民国七十二年内 （1924-1983） 阳男，阴女（艮） 阴男，阳女（坤）
     * <p>
     * 下元 民国七十三年以后六十年内 男（离），女（兑）
     */
    private static String calReminder5(Integer yearDigit, String gender, String yy) {

        // 上元
        if (yearDigit <= 1923) {
            if ("男".equals(gender)) {
                return "艮";
            } else {
                return "坤";
            }
            // 中元
        } else if (yearDigit <= 1983) {
            if ("阳男".equals(yy) || "阴女".equals(yy)) {
                return "艮";
            } else {
                return "离";
            }
            // 下元
        } else {
            if ("男".equals(gender)) {
                return "离";
            } else {
                return "兑";
            }
        }
    }

    /**
     * 算天数
     */
    private static Integer calHDigitRemainder(Integer hDigit) {

        if (hDigit == 20 || hDigit == 10 || hDigit == 30 || hDigit == 40 || hDigit == 50) {
            return 5;
        }

        if (hDigit < 20) {

            // 小于20的数 除十取余
            return hDigit % 10;

        } else if (hDigit <= 25) {

            // 20到25的数 除二十取余
            return hDigit % 20;

        } else {

            // 大于25的数 先除二十五取余
            int remainder = hDigit % 25;

            if (remainder == 20 || remainder == 10) {
                return 5;
            }
            // 若余数≥10，则再除十取余
            return (remainder >= 10) ? remainder % 10 : remainder;
        }
    }

    /**
     * 算地数
     */
    private static Integer calEDigitRemainder(Integer eDigit) {

        if (eDigit == 20 || eDigit == 50) {
            return 2;
        }

        if (eDigit == 10 || eDigit == 40) {
            return 1;
        }


        if (eDigit < 10) { // 个位数直接返回
            return eDigit;

        } else if (eDigit < 30) { // 10-29取个位数
            return eDigit % 10;

        } else if (eDigit == 30) { // 30特殊处理
            return 3;

        } else {
            return calEDigitRemainder(eDigit - 30); // 大于30递归减去30
        }
    }

    /**
     * 取双数作为地数
     */
    private static Integer calEDigit(List<Integer> digitByHE) {

        List<Integer> collect = digitByHE.stream().filter(num -> num % 2 == 0).collect(Collectors.toList());

        return collect.stream().mapToInt(Integer::intValue).sum();
    }

    /**
     * 取单数作为天数
     */
    private static Integer calHDigit(List<Integer> digitByHE) {

        List<Integer> oddsStream = digitByHE.stream().filter(n -> n % 2 != 0).collect(Collectors.toList());

        return oddsStream.stream().mapToInt(Integer::intValue).sum();
    }


    /*
     * 天干取数
     * @param hIndex 天干值
     */
    private static Integer calDigitByH(String hIndex) {

        switch (hIndex) {

            case "甲":
            case "壬":

                return 6;

            case "乙":
            case "癸":

                return 2;
            case "丙":

                return 8;
            case "丁":

                return 7;
            case "戊":

                return 1;
            case "己":

                return 9;
            case "庚":

                return 3;
            case "辛":

                return 4;
        }

        return 0;
    }

    /*
     * 地支取数
     * @param hIndex 天干值
     */
    private static List<Integer> calDigitByE(String eIndex) {

        switch (eIndex) {
            case "亥":
            case "子":

                return Arrays.asList(1, 6);

            case "寅":
            case "卯":

                return Arrays.asList(3, 8);

            case "巳":
            case "午":

                return Arrays.asList(2, 7);

            case "申":
            case "酉":

                return Arrays.asList(4, 9);

            case "辰":
            case "戌":
            case "丑":
            case "未":

                return Arrays.asList(5, 10);
        }

        return Arrays.asList(0, 0);

    }

    /**
     * 根据计算天数地数找到对应的卦象
     */

    private static String calGua8(Integer digit) {

        switch (digit) {
            case 1:
                return "坎";
            case 2:
                return "坤";
            case 3:
                return "震";
            case 4:
                return "巽";
            case 6:
                return "乾";
            case 7:
                return "兑";
            case 8:
                return "艮";
            case 9:
                return "离";
        }

        return NULL_STR;
    }

    /**
     * 将八卦转为64卦
     * <p>
     * 入参写成「上卦名 + 下卦名」，两个字符都必须是八卦名（乾坎艮震巽离坤兑），
     * 共 64 个组合一一对应。若误写成卦象（如「兑雷」而非「兑震」），switch 匹配不到会返回空值，
     * 表现为先天卦 / 后天卦整条为空 —— 本表历史上的「兑雷」「坎泽」两处即此类笔误，已修正为
     * 「兑震」（泽雷随）与「坎兑」（水泽节）。
     */
    private static String calGua64(String data) {

        // 1.乾卦
        switch (data) {
            case "乾乾":

                return "乾为天 ䷀";

            // 2.坤卦
            case "坤坤":

                return "坤为地 ䷁";

            // 3.水天需
            case "坎乾":

                return "水天需 ䷄";

            // 4.山天大畜
            case "艮乾":

                return "山天大畜 ䷙";

            // 5.雷天大壮
            case "震乾":

                return "雷天大壮 ䷡";

            // 6.风天小畜
            case "巽乾":

                return "风天小畜 ䷈";

            // 7.火天大有
            case "离乾":

                return "火天大有 ䷍";

            // 8.地天泰
            case "坤乾":

                return "地天泰 ䷊";
            // 9.泽天夬
            case "兑乾":

                return "泽天夬 ䷪";

            // 10.天水讼
            case "乾坎":

                return "天水讼 ䷅";
            // 11.坎为水
            case "坎坎":

                return "坎为水 ䷜";
            // 12.山水蒙
            case "艮坎":

                return "山水蒙 ䷃";

            // 13.雷水解
            case "震坎":

                return "雷水解 ䷧";

            // 14.风水涣
            case "巽坎":

                return "风水涣 ䷺";

            // 15.火水未济卦
            case "离坎":

                return "火水未济 ䷿";

            // 16.地水师
            case "坤坎":

                return "地水师 ䷆";

            // 17.泽水困
            case "兑坎":

                return "泽水困 ䷮";

            // 18.天山遁
            case "乾艮":

                return "天山遁 ䷠";

            // 19.水山蹇
            case "坎艮":

                return "水山蹇 ䷦";

            // 20.艮为山
            case "艮艮":

                return "艮为山 ䷳";

            // 21.雷山小过
            case "震艮":

                return "雷山小过 ䷽";

            // 22.风山渐
            case "巽艮":

                return "风山渐 ䷴";

            // 23.火山旅
            case "离艮":

                return "火山旅 ䷷";
            // 24.地山谦
            case "坤艮":

                return "地山谦 ䷎";

            // 25.泽山咸
            case "兑艮":

                return "泽山咸 ䷞";

            // 26.天雷无妄
            case "乾震":

                return "天雷无妄 ䷘";
            // 27.水雷屯
            case "坎震":

                return "水雷屯 ䷂";

            // 28.山雷颐
            case "艮震":

                return "山雷颐 ䷚";
            // 29.震为雷
            case "震震":

                return "震为雷 ䷲";

            // 30.风雷益
            case "巽震":

                return "风雷益 ䷩";

            // 31.火雷噬嗑
            case "离震":

                return "火雷噬嗑 ䷔";
            // 32.地雷复
            case "坤震":

                return "地雷复 ䷗";

            // 33.泽雷随
            case "兑震":

                return "泽雷随 ䷐";

            // 34.天风姤
            case "乾巽":

                return "天风姤 ䷫";

            // 35.水风井
            case "坎巽":

                return "水风井 ䷯";

            // 36.雷风恒
            case "震巽":

                return "雷风恒 ䷟";

            // 37.火风鼎
            case "离巽":

                return "火风鼎 ䷱";

            // 38.地风升
            case "坤巽":

                return "地风升 ䷭";

            // 39.泽风大过
            case "兑巽":

                return "泽风大过 ䷛";

            // 40.巽为风
            case "巽巽":

                return "巽为风 ䷸";

            // 41.山风蛊
            case "艮巽":

                return "山风蛊 ䷑";

            // 42.天火同人
            case "乾离":

                return "天火同人 ䷌";

            // 43.水火既济卦
            case "坎离":

                return "水火既济 ䷾";

            // 44.地泽临
            case "坤兑":

                return "地泽临 ䷒";

            // 45.山火贲
            case "艮离":

                return "山火贲 ䷕";

            // 46.山泽损
            case "艮兑":

                return "山泽损 ䷨";

            // 47.风火家人
            case "巽离":

                return "风火家人 ䷤";
            // 48.地火明夷
            case "坤离":

                return "地火明夷 ䷣";
            // 49.雷火丰
            case "震离":

                return "雷火丰 ䷶";

            // 50.泽地萃
            case "兑坤":

                return "泽地萃 ䷬";

            // 51.水泽节
            case "坎兑":

                return "水泽节 ䷻";

            // 52.离为火
            case "离离":

                return "离为火 ䷝";

            // 53.兑为泽
            case "兑兑":

                return "兑为泽 ䷹";

            // 54.火泽睽
            case "离兑":

                return "火泽睽 ䷥";

            // 55.泽火革
            case "兑离":

                return "泽火革 ䷰";

            // 56.风泽中孚
            case "巽兑":

                return "风泽中孚 ䷼";

            // 57.火地晋
            case "离坤":

                return "火地晋 ䷢";

            // 58.雷泽归妹
            case "震兑":

                return "雷泽归妹 ䷵";

            // 59.山地剥
            case "艮坤":

                return "山地剥 ䷖";

            // 60.天泽履
            case "乾兑":

                return "天泽履 ䷉";

            // 61.水地比
            case "坎坤":

                return "水地比 ䷇";

            // 62.雷地豫
            case "震坤":

                return "雷地豫 ䷏";

            // 63.天地否
            case "乾坤":

                return "天地否 ䷋";

            // 64. 风地观
            case "巽坤":

                return "风地观 ䷓";
        }
        return NULL_STR;
    }

    }
