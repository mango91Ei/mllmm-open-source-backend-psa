package com.mllmm.opensource.api.psa.utils;


import com.mllmm.opensource.api.psa.model.dto.PsaRequestDto;
import com.mllmm.opensource.api.psa.model.po.DecideSPSPo;
import com.mllmm.opensource.api.psa.model.po.req.PsaRequestPo;
import com.mllmm.opensource.api.psa.solarTerm.utils.ConsQ;
import com.mllmm.opensource.api.psa.solarTerm.utils.arrange.model.SolarTermLunarHEResult;
import com.mllmm.opensource.api.utils.HEChangeUtils;
import com.mllmm.opensource.api.utils.GlobalCons;
import com.mllmm.opensource.api.utils.LunarUtil;

import java.util.*;

import static com.mllmm.opensource.api.psa.utils.PsaCons.*;

/**
 * 紫微斗数 转换工具类
 *
 * @author mango
 * {@code @date} 2024/6/24 16:26
 */
public class PsaUtils {

    /**
     * 地支顺序数组
     */
    private static final String[] BRANCHES = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};

    /**
     * 地支到索引的映射
     */
    private static final Map<String, Integer> BRANCH_INDEX_MAP = new HashMap<>();

    /* 初始化地支索引映射 */
    static {

        for (int i = 0; i < BRANCHES.length; i++) {

            BRANCH_INDEX_MAP.put(BRANCHES[i], i);
        }
    }

    /**
     * 计算三台八座的位置
     */
    public static Map<String, String> calculateSanTaiBaZuo(String leftAssistantPalace, String rightAssistantPalace, int lunarBirthday) {
        Map<String, String> result = new HashMap<>();

        // 验证输入
        if (!BRANCH_INDEX_MAP.containsKey(leftAssistantPalace) || !BRANCH_INDEX_MAP.containsKey(rightAssistantPalace) || lunarBirthday < 1 || lunarBirthday > 30) {
            throw new IllegalArgumentException("参数错误::地支无效或生日超出范围（1-30）");
        }

        int leftIndex = BRANCH_INDEX_MAP.get(leftAssistantPalace);
        int rightIndex = BRANCH_INDEX_MAP.get(rightAssistantPalace);

        // 实际移动步数
        int steps = lunarBirthday - 1;

        // 三台计算::从左辅宫顺行 steps 步
        int sanTaiIndex = (leftIndex + steps) % 12;
        result.put(SAN_TAI_STAR, BRANCHES[sanTaiIndex]);

        // 八座计算::从右弼宫逆行 steps 步（修复负数问题）
        int bazuoIndex = (rightIndex - steps) % 12;

        if (bazuoIndex < 0) {
            // 负数转正（如 -1 → 11）
            bazuoIndex += 12;
        }
        result.put(BA_ZUO_STAR, BRANCHES[bazuoIndex]);

        return result;
    }

    /**
     * 准确计算恩光和天贵的位置
     */
    public static Map<String, String> calculateEnGuangTianGui(String wenChangPalace, String wenQuPalace, int lunarBirthday) {
        Map<String, String> result = new HashMap<>();

        // 验证输入有效性
        if (!BRANCH_INDEX_MAP.containsKey(wenChangPalace) || !BRANCH_INDEX_MAP.containsKey(wenQuPalace) || lunarBirthday < 1 || lunarBirthday > 30) {
            throw new IllegalArgumentException("输入参数无效");
        }

        int wenChangIndex = BRANCH_INDEX_MAP.get(wenChangPalace);
        int wenQuIndex = BRANCH_INDEX_MAP.get(wenQuPalace);

        /* 计算恩光位置 */
        // 数到生日当天位置
        int enGuangIndex = (wenChangIndex + lunarBirthday - 1) % 12;
        // 退后一步 - 处理负数情况
        enGuangIndex = (enGuangIndex - 1 + 12) % 12;
        result.put(EN_GUANG_STAR, BRANCHES[enGuangIndex]);

        /* 计算天贵位置 */
        // 数到生日当天位置
        int tianGuiIndex = (wenQuIndex + lunarBirthday - 1) % 12;
        // 退后一步 - 处理负数情况
        tianGuiIndex = (tianGuiIndex - 1 + 12) % 12;
        result.put(TIAN_GUI_STAR, BRANCHES[tianGuiIndex]);

        return result;
    }


    /**
     * 紫微斗数中文数字转阿拉伯数字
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

                return "31";
        }

        return PsaCons.NULL_STR;
    }


    /**
     * 将当前小时字符串转为小时数字
     *
     * @param currentHour 当前小时字符串
     * @return 小时数字
     */
    public static Integer getCurrentHour(String currentHour) {


        switch (currentHour) {
            case "01":

                return 1;
            case "02":

                return 2;
            case "03":

                return 3;
            case "04":

                return 4;
            case "05":

                return 5;
            case "06":

                return 6;
            case "07":

                return 7;
            case "08":

                return 8;
            case "09":

                return 9;
            case "10":

                return 10;
            case "11":

                return 11;
            case "12":

                return 12;
            case "13":

                return 13;
            case "14":

                return 14;
            case "15":

                return 15;
            case "16":

                return 16;
            case "17":

                return 17;
            case "18":

                return 18;
            case "19":

                return 19;
            case "20":

                return 20;
            case "21":

                return 21;
            case "22":

                return 22;
            case "23":

                return 23;

            case "00":
            case "24":

                return 24;
        }


        return null;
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

        if (currentHour >= 23) {

            return "子";
        }

        return PsaCons.NULL_STR;

    }


    /**
     * 获取当前时支
     *
     * @param currentHourStr 当前小时字符串
     * @return 当前时支
     */
    public static String changeShiZhi(String currentHourStr) {

        Integer currentHour = getCurrentHour(currentHourStr);

        return getShiZhi(currentHour);
    }


                /**
     * 获取紫微星所在地支宫
     */
    public static String getSPSBelongE(DecideSPSPo decideSPSPo, String shengRi) {

        // 初一
        switch (shengRi) {
            case GlobalCons.CHU_YI_1:
                return decideSPSPo.getChuYi();

            // 初二
            case GlobalCons.CHU_ER_2:
                return decideSPSPo.getChuEr();

            // 初三
            case GlobalCons.CHU_SAN_3:
                return decideSPSPo.getChuSan();

            // 初四
            case GlobalCons.CHU_SI_4:
                return decideSPSPo.getChuSi();

            // 初五
            case GlobalCons.CHU_WU_5:
                return decideSPSPo.getChuWu();

            // 初六
            case GlobalCons.CHU_LIU_6:
                return decideSPSPo.getChuLiu();

            // 初七
            case GlobalCons.CHU_QI_7:
                return decideSPSPo.getChuQi();

            // 初八
            case GlobalCons.CHU_BA_8:
                return decideSPSPo.getChuBa();

            // 初九
            case GlobalCons.CHU_JIU_9:
                return decideSPSPo.getChuJiu();

            // 初十
            case GlobalCons.CHU_SHI_10:
                return decideSPSPo.getChuShi();

            // 十一
            case GlobalCons.SHI_YI_11:
                return decideSPSPo.getShiYi();

            // 十二
            case GlobalCons.SHI_ER_12:
                return decideSPSPo.getShiEr();

            // 十三
            case GlobalCons.SHI_SAN_13:
                return decideSPSPo.getShiSan();

            // 十四
            case GlobalCons.SHI_SI_14:
                return decideSPSPo.getShiSi();

            // 十五
            case GlobalCons.SHI_WU_15:
                return decideSPSPo.getShiWu();

            // 十六
            case GlobalCons.SHI_LIU_16:
                return decideSPSPo.getShiLiu();

            // 十七
            case GlobalCons.SHI_QI_17:
                return decideSPSPo.getShiQi();

            // 十八
            case GlobalCons.SHI_BA_18:
                return decideSPSPo.getShiBa();

            // 十九
            case GlobalCons.SHI_JIU_19:
                return decideSPSPo.getShiJiu();

            // 二十
            case GlobalCons.ER_SHI_20:
                return decideSPSPo.getErShi();

            // 二一
            case GlobalCons.ER_YI_21:
                return decideSPSPo.getErYi();

            // 二二
            case GlobalCons.ER_ER_22:
                return decideSPSPo.getErEr();

            // 二三
            case GlobalCons.ER_SAN_23:
                return decideSPSPo.getErSan();

            // 二四
            case GlobalCons.ER_SI_24:
                return decideSPSPo.getErSi();

            // 二五
            case GlobalCons.ER_WU_25:
                return decideSPSPo.getErWu();

            // 二六
            case GlobalCons.ER_LIU_26:
                return decideSPSPo.getErLiu();

            // 二七
            case GlobalCons.ER_QI_27:
                return decideSPSPo.getErQi();

            // 二八
            case GlobalCons.ER_BA_28:
                return decideSPSPo.getErBa();

            // 二九
            case GlobalCons.ER_JIU_29:
                return decideSPSPo.getErJiu();

            // 三十
            case GlobalCons.SAN_SHI_30:
                return decideSPSPo.getSanShi();
        }

        return GlobalCons.NULL_STR;

    }

    /**
     * 定命主
     *
     * @param mingGong 命宫
     */
    public static String mingZhu(String mingGong) {

        switch (mingGong) {
            case GlobalCons.ZI:
                return "贪狼";

            case GlobalCons.CHOU:

            case GlobalCons.HAI:
                return "巨门";

            case GlobalCons.YIN:

            case GlobalCons.XU:
                return "禄存";

            case GlobalCons.MAO:

            case GlobalCons.YOU:
                return "文曲";

            case GlobalCons.CHEN:

            case GlobalCons.SHEN:
                return "廉贞";

            case GlobalCons.SI:
            case GlobalCons.WEI:
                return "武曲";

            case GlobalCons.WU:
                return "破军";
        }

        return GlobalCons.NULL_STR;
    }

    /**
     * 定身主
     *
     * @param nianZhi 年支
     */
    public static String shenZhu(String nianZhi) {

        switch (nianZhi) {
            case GlobalCons.ZI:

            case GlobalCons.WU:
                return "火星";

            case GlobalCons.CHOU:

            case GlobalCons.WEI:
                return "天相";

            case GlobalCons.YIN:

            case GlobalCons.SHEN:
                return "天梁";

            case GlobalCons.MAO:

            case GlobalCons.YOU:
                return "天同";

            case GlobalCons.CHEN:

            case GlobalCons.XU:
                return "文昌";

            case GlobalCons.SI:

            case GlobalCons.HAI:
                return "天机";

        }

        return GlobalCons.NULL_STR;
    }

    /**
     * 请求参数转换
     *
     * <p>由原 {@code PsaParamsUtils} 合并而来：把请求 DTO 转换为排盘所需的
     * {@link PsaRequestPo}（农历年月日、四柱年干年支、生月、生日、时支等）。</p>
     *
     * @param dto 请求参数
     */
    public static PsaRequestPo getParamsPo(PsaRequestDto dto) throws Exception {

        // 当前排列日期
        String arrangeDate = dto.getArrangeDate();

        SolarTermLunarHEResult qmLunarHEResult = HEChangeUtils.generateHE(arrangeDate);

        // 性别
        String gender = dto.getGender();

        PsaRequestPo po = new PsaRequestPo();
        po.setGender(gender);
        po.setArrangeDate(arrangeDate);

        // 截取参数传入时间的年份
        String paramsYear = arrangeDate.substring(0, 4);

        // 截取传入时间的月份
        String paramsMonth = arrangeDate.substring(5, 7);

        // 截取传入时间的日期
        String paramsDay = arrangeDate.substring(8, 10);

        // 截取传入时间的小时
        String paramsHour = arrangeDate.substring(11, 13);

        // 将数据转为农历信息
        String lunarDateString = LunarUtil.getLunarDateString(Integer.parseInt(paramsYear), Integer.parseInt(paramsMonth), Integer.parseInt(paramsDay));

        // 对转换结果信息进行切割
        String[] split = lunarDateString.split(GlobalCons.SPLIT_SPACE);

        // 干支年
        String heYear = split[1];
        // 汉字数字月
        String s1 = split[2];
        // 汉字数字时
        String s2 = split[3];


        /* 生年 */
        po.setYearOfBirth(paramsYear);
        // 年干
        String yearH = heYear.substring(0, 1);
        po.setYearH(yearH);
        // 年支
        String yearE = heYear.substring(1, 2);
        po.setYearE(yearE);


        /* 月汉字数字转阿拉伯数字 */
        String monthDigit = getArabicNumerals(s1);

        /* 出生月是否为闰月*/
        // 是否为闰月
        String leapMonth = LunarUtil.isLeapMonth(arrangeDate);
        // 闰月按下月算
        if (leapMonth.equals(PsaCons.YES)) {
            monthDigit = (Integer.parseInt(monthDigit) + 1) + PsaCons.NULL_STR;
        }
        po.setMonthOfBirth(monthDigit);
        po.setIsLeapMonth(leapMonth);

        /* 日汉字数字转阿拉伯数字 */
        String dayDigit = getArabicNumerals(s2);
        po.setDayOfBirth(dayDigit);


        /* 生时 */
        po.setTimeOfBirth(paramsHour);

        // 时支
        String hourE = getHourStr(arrangeDate);
        po.setHourE(hourE);

        return po;
    }


    /**
     * 获取当前时支
     *
     * @param paramsDate 当前时间 时间格式为 yyyy-MM-dd HH:mm:ss
     * @return 当前时支
     */
    public static String getHourStr(String paramsDate) {

        // 获取当前小时
        String substring = paramsDate.substring(11, 13);

        return changeShiZhi(substring);
    }


    /**
     * 数字与阴阳转换
     */
    public static String changeYinYang(String code) {

        if (code.equals(GlobalCons.YIN_0)) {

            return "阴";
        }
        return "阳";
    }


        /**
     * 计算小流年
     *
     * @param yearE 年支
     */
    public static Map<String, String> countFleetingTime(String yearE) {

        Map<String, String> map = null;

        List<String> cycle12 = null;

        switch (yearE) {

            case ConsQ.E_ZI:

                cycle12 = Arrays.asList("子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥");
                map = genMap(cycle12);

                break;

            case ConsQ.E_CHOU:

                cycle12 = Arrays.asList("丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥", "子");
                map = genMap(cycle12);

                break;

            case ConsQ.E_YIN:

                cycle12 = Arrays.asList("寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥", "子", "丑");
                map = genMap(cycle12);

                break;

            case ConsQ.E_MAO:

                cycle12 = Arrays.asList("卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥", "子", "丑", "寅");
                map = genMap(cycle12);

                break;

            case ConsQ.E_CHEN:

                cycle12 = Arrays.asList("辰", "巳", "午", "未", "申", "酉", "戌", "亥", "子", "丑", "寅", "卯");
                map = genMap(cycle12);

                break;

            case ConsQ.E_SI:

                cycle12 = Arrays.asList("巳", "午", "未", "申", "酉", "戌", "亥", "子", "丑", "寅", "卯", "辰");
                map = genMap(cycle12);

                break;

            case ConsQ.E_WU:

                cycle12 = Arrays.asList("午", "未", "申", "酉", "戌", "亥", "子", "丑", "寅", "卯", "辰", "巳");
                map = genMap(cycle12);

                break;

            case ConsQ.E_WEI:

                cycle12 = Arrays.asList("未", "申", "酉", "戌", "亥", "子", "丑", "寅", "卯", "辰", "巳", "午");
                map = genMap(cycle12);

                break;

            case ConsQ.E_SHEN:

                cycle12 = Arrays.asList("申", "酉", "戌", "亥", "子", "丑", "寅", "卯", "辰", "巳", "午", "未");
                map = genMap(cycle12);

                break;

            case ConsQ.E_YOU:

                cycle12 = Arrays.asList("酉", "戌", "亥", "子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申");
                map = genMap(cycle12);

                break;

            case ConsQ.E_XU:

                cycle12 = Arrays.asList("戌", "亥", "子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉");
                map = genMap(cycle12);

                break;

            case ConsQ.E_HAI:

                cycle12 = Arrays.asList("亥", "子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌");
                map = genMap(cycle12);

                break;

        }

        return map;
    }

    private static Map<String, String> genMap(List<String> cycle12) {

        Map<String, String> map = new HashMap<>();

        // 宫位1
        String eInfo_01 = cycle12.get(0);
        map.put(eInfo_01, "1,13,25,37,49");

        // 宫位2
        String eInfo_02 = cycle12.get(1);
        map.put(eInfo_02, "2,14,26,38,50");

        // 宫位3
        String eInfo_03 = cycle12.get(2);
        map.put(eInfo_03, "3,15,27,39,51");

        // 宫位4
        String eInfo_04 = cycle12.get(3);
        map.put(eInfo_04, "4,16,28,40,52");

        // 宫位5
        String eInfo_05 = cycle12.get(4);
        map.put(eInfo_05, "5,17,29,41,53");

        // 宫位6
        String eInfo_06 = cycle12.get(5);
        map.put(eInfo_06, "6,18,30,42,54");

        // 宫位7
        String eInfo_07 = cycle12.get(6);
        map.put(eInfo_07, "7,19,31,43,55");

        // 宫位8
        String eInfo_08 = cycle12.get(7);
        map.put(eInfo_08, "8,20,32,44,56");

        // 宫位9
        String eInfo_09 = cycle12.get(8);
        map.put(eInfo_09, "9,21,33,45,57");

        // 宫位10
        String eInfo_10 = cycle12.get(9);
        map.put(eInfo_10, "10,22,34,46,58");

        // 宫位11
        String eInfo_11 = cycle12.get(10);
        map.put(eInfo_11, "11,23,35,47,59");

        // 宫位12
        String eInfo_12 = cycle12.get(11);
        map.put(eInfo_12, "12,24,36,48,60");

        return map;
    }


    }
