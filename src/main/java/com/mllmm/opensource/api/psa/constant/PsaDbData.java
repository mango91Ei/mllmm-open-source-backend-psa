package com.mllmm.opensource.api.psa.constant;

import com.mllmm.opensource.api.psa.model.po.YearHPo;
import com.mllmm.opensource.api.psa.model.po.MingShenGongPo;
import com.mllmm.opensource.api.psa.model.po.Palace12Po;
import com.mllmm.opensource.api.psa.model.po.YearHPalace12Po;
import com.mllmm.opensource.api.psa.model.po.FiveElementSetPo;
import com.mllmm.opensource.api.psa.model.po.DecideSPSPo;
import com.mllmm.opensource.api.psa.model.po.SPSDecideStarsPo;
import com.mllmm.opensource.api.psa.model.po.TianFuStarsPo;
import com.mllmm.opensource.api.psa.model.po.HourOfBirthStarsPo;
import com.mllmm.opensource.api.psa.model.po.MonthOfBirthStarsPo;
import com.mllmm.opensource.api.psa.model.po.YearHStarsPo;
import com.mllmm.opensource.api.psa.model.po.YearEStarsPo;
import com.mllmm.opensource.api.psa.model.po.StartMaximumLimitPo;
import com.mllmm.opensource.api.psa.model.po.StartSmallLimitPo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * 紫微斗数排盘（arrange）计算所用数据库数据的硬编码集合。
 *
 * @author mango
 */
public final class PsaDbData {

    private PsaDbData() {
    }

    // ----- 天干（10）-----
    public static final String JIA = "甲";
    public static final String YI = "乙";
    public static final String BING = "丙";
    public static final String DING = "丁";
    public static final String WU_GAN = "戊";
    public static final String JI = "己";
    public static final String GENG = "庚";
    public static final String XIN = "辛";
    public static final String REN = "壬";
    public static final String GUI = "癸";

    // ----- 地支（12）-----

    public static final String ZI = "子";
    public static final String CHOU = "丑";
    public static final String YIN = "寅";
    public static final String MAO = "卯";
    public static final String CHEN = "辰";
    public static final String SI = "巳";
    public static final String WU_ZHI = "午";
    public static final String WEI = "未";
    public static final String SHEN = "申";
    public static final String YOU = "酉";
    public static final String XU = "戌";
    public static final String HAI = "亥";

    // ----- 性别（4）-----

    public static final String NAN = "男";
    public static final String NV = "女";
    public static final String YANG_NAN = "阳男";
    public static final String YIN_NV = "阴女";
    public static final String YIN_NAN = "阴男";
    public static final String YANG_NV = "阳女";

    // ----- 五行局（5）-----

    public static final String SHUI_ER_JU = "水二局";
    public static final String MU_SAN_JU = "木三局";
    public static final String JIN_SI_JU = "金四局";
    public static final String TU_WU_JU = "土五局";
    public static final String HUO_LIU_JU = "火六局";

    // ----- 数字字符串（13）-----

    public static final String STR_0 = "0";
    public static final String STR_1 = "1";
    public static final String STR_2 = "2";
    public static final String STR_3 = "3";
    public static final String STR_4 = "4";
    public static final String STR_5 = "5";
    public static final String STR_6 = "6";
    public static final String STR_7 = "7";
    public static final String STR_8 = "8";
    public static final String STR_9 = "9";
    public static final String STR_10 = "10";
    public static final String STR_11 = "11";
    public static final String STR_12 = "12";

    // ----- 五行（5）-----

    public static final String MU = "木";
    public static final String HUO = "火";
    public static final String TU = "土";
    public static final String JIN = "金";
    public static final String SHUI = "水";

    // ----- 方位（5）-----

    public static final String DONG = "东";
    public static final String NAN_FANG = "南";
    public static final String XI = "西";
    public static final String BEI = "北";
    public static final String ZHONG = "中";


    /**
     * 8 位随机字符串 id，类加载期间保证全局不重复
     */
    private static final Set<String> USED_IDS = new HashSet<>();


    /**
     * 表：tian_gan（天干（年干定阴阳五行））
     */
    public static final List<YearHPo> tianGan = new ArrayList<>();

    /**
     * 表：ming_shen_gong（定命宫身宫所在地支位）
     */
    public static final List<MingShenGongPo> mingShenGong = new ArrayList<>();

    /**
     * 表：gong_12（定十二宫）
     */
    public static final List<Palace12Po> gong12 = new ArrayList<>();

    /**
     * 表：nian_gan_gong_12（年干定十二宫天干）
     */
    public static final List<YearHPalace12Po> nianGanGong12 = new ArrayList<>();

    /**
     * 表：wu_xing_ju（定五行局）
     */
    public static final List<FiveElementSetPo> wuXingJu = new ArrayList<>();

    /**
     * 表：zi_wei_xing（定紫微星）
     */
    public static final List<DecideSPSPo> ziWeiXing = new ArrayList<>();

    /**
     * 表：zi_wei_stars（安紫微诸星表）
     */
    public static final List<SPSDecideStarsPo> ziWeiStars = new ArrayList<>();

    /**
     * 表：tian_fu_stars（安天府诸星表）
     */
    public static final List<TianFuStarsPo> tianFuStars = new ArrayList<>();

    /**
     * 表：sheng_shi_stars（生时（生时+年支）定诸星）
     */
    public static final List<HourOfBirthStarsPo> shengShiStars = new ArrayList<>();

    /**
     * 表：sheng_yue_stars（生月定诸星）
     */
    public static final List<MonthOfBirthStarsPo> shengYueStars = new ArrayList<>();

    /**
     * 表：nian_gan_stars（年干定诸星）
     */
    public static final List<YearHStarsPo> nianGanStars = new ArrayList<>();

    /**
     * 表：nian_zhi_stars（年支定诸星）
     */
    public static final List<YearEStarsPo> nianZhiStars = new ArrayList<>();

    /**
     * 表：qi_da_xian（起大限）
     */
    public static final List<StartMaximumLimitPo> qiDaXian = new ArrayList<>();

    /**
     * 表：qi_xiao_xian（起小限）
     */
    public static final List<StartSmallLimitPo> qiXiaoXian = new ArrayList<>();

    static {
        /* ----- tian_gan：天干（年干定阴阳五行），共 10 条 ----- */
        tianGan.add(yearH(JIA, STR_1, MU, DONG));
        tianGan.add(yearH(YI, STR_0, MU, DONG));
        tianGan.add(yearH(BING, STR_1, HUO, NAN_FANG));
        tianGan.add(yearH(DING, STR_0, HUO, NAN_FANG));
        tianGan.add(yearH(WU_GAN, STR_1, TU, ZHONG));
        tianGan.add(yearH(JI, STR_0, TU, ZHONG));
        tianGan.add(yearH(GENG, STR_1, JIN, XI));
        tianGan.add(yearH(XIN, STR_0, JIN, XI));
        tianGan.add(yearH(REN, STR_1, SHUI, BEI));
        tianGan.add(yearH(GUI, STR_0, SHUI, BEI));


        /* ----- ming_shen_gong：定命宫身宫所在地支位，共 144 条 ----- */
        mingShenGong.add(mingShenGong(ZI, STR_1, YIN, YIN));
        mingShenGong.add(mingShenGong(ZI, STR_2, MAO, MAO));
        mingShenGong.add(mingShenGong(ZI, STR_3, CHEN, CHEN));
        mingShenGong.add(mingShenGong(ZI, STR_4, SI, SI));
        mingShenGong.add(mingShenGong(ZI, STR_5, WU_ZHI, WU_ZHI));
        mingShenGong.add(mingShenGong(ZI, STR_6, WEI, WEI));
        mingShenGong.add(mingShenGong(ZI, STR_7, SHEN, SHEN));
        mingShenGong.add(mingShenGong(ZI, STR_8, YOU, YOU));
        mingShenGong.add(mingShenGong(ZI, STR_9, XU, XU));
        mingShenGong.add(mingShenGong(ZI, STR_10, HAI, HAI));
        mingShenGong.add(mingShenGong(ZI, STR_11, ZI, ZI));
        mingShenGong.add(mingShenGong(ZI, STR_12, CHOU, CHOU));
        mingShenGong.add(mingShenGong(CHOU, STR_1, CHOU, MAO));
        mingShenGong.add(mingShenGong(CHOU, STR_2, YIN, CHEN));
        mingShenGong.add(mingShenGong(CHOU, STR_3, MAO, SI));
        mingShenGong.add(mingShenGong(CHOU, STR_4, CHEN, WU_ZHI));
        mingShenGong.add(mingShenGong(CHOU, STR_5, SI, WEI));
        mingShenGong.add(mingShenGong(CHOU, STR_6, WU_ZHI, SHEN));
        mingShenGong.add(mingShenGong(CHOU, STR_7, WEI, YOU));
        mingShenGong.add(mingShenGong(CHOU, STR_8, SHEN, XU));
        mingShenGong.add(mingShenGong(CHOU, STR_9, YOU, HAI));
        mingShenGong.add(mingShenGong(CHOU, STR_10, XU, ZI));
        mingShenGong.add(mingShenGong(CHOU, STR_11, HAI, CHOU));
        mingShenGong.add(mingShenGong(CHOU, STR_12, ZI, YIN));
        mingShenGong.add(mingShenGong(YIN, STR_1, ZI, CHEN));
        mingShenGong.add(mingShenGong(YIN, STR_2, CHOU, SI));
        mingShenGong.add(mingShenGong(YIN, STR_3, YIN, WU_ZHI));
        mingShenGong.add(mingShenGong(YIN, STR_4, MAO, WEI));
        mingShenGong.add(mingShenGong(YIN, STR_5, CHEN, SHEN));
        mingShenGong.add(mingShenGong(YIN, STR_6, SI, YOU));
        mingShenGong.add(mingShenGong(YIN, STR_7, WU_ZHI, XU));
        mingShenGong.add(mingShenGong(YIN, STR_8, WEI, HAI));
        mingShenGong.add(mingShenGong(YIN, STR_9, SHEN, ZI));
        mingShenGong.add(mingShenGong(YIN, STR_10, YOU, CHOU));
        mingShenGong.add(mingShenGong(YIN, STR_11, XU, YIN));
        mingShenGong.add(mingShenGong(YIN, STR_12, HAI, MAO));
        mingShenGong.add(mingShenGong(MAO, STR_1, HAI, SI));
        mingShenGong.add(mingShenGong(MAO, STR_2, ZI, WU_ZHI));
        mingShenGong.add(mingShenGong(MAO, STR_3, CHOU, WEI));
        mingShenGong.add(mingShenGong(MAO, STR_4, YIN, SHEN));
        mingShenGong.add(mingShenGong(MAO, STR_5, MAO, YOU));
        mingShenGong.add(mingShenGong(MAO, STR_6, CHEN, XU));
        mingShenGong.add(mingShenGong(MAO, STR_7, SI, HAI));
        mingShenGong.add(mingShenGong(MAO, STR_8, WU_ZHI, ZI));
        mingShenGong.add(mingShenGong(MAO, STR_9, WEI, CHOU));
        mingShenGong.add(mingShenGong(MAO, STR_10, SHEN, YIN));
        mingShenGong.add(mingShenGong(MAO, STR_11, YOU, MAO));
        mingShenGong.add(mingShenGong(MAO, STR_12, XU, CHEN));
        mingShenGong.add(mingShenGong(CHEN, STR_1, XU, WU_ZHI));
        mingShenGong.add(mingShenGong(CHEN, STR_3, ZI, SHEN));
        mingShenGong.add(mingShenGong(CHEN, STR_2, HAI, WEI));
        mingShenGong.add(mingShenGong(CHEN, STR_4, CHOU, YOU));
        mingShenGong.add(mingShenGong(CHEN, STR_5, YIN, XU));
        mingShenGong.add(mingShenGong(CHEN, STR_6, MAO, HAI));
        mingShenGong.add(mingShenGong(CHEN, STR_7, CHEN, ZI));
        mingShenGong.add(mingShenGong(CHEN, STR_8, SI, CHOU));
        mingShenGong.add(mingShenGong(CHEN, STR_9, WU_ZHI, YIN));
        mingShenGong.add(mingShenGong(CHEN, STR_10, WEI, MAO));
        mingShenGong.add(mingShenGong(CHEN, STR_11, SHEN, CHEN));
        mingShenGong.add(mingShenGong(CHEN, STR_12, YOU, SI));
        mingShenGong.add(mingShenGong(SI, STR_1, YOU, WEI));
        mingShenGong.add(mingShenGong(SI, STR_2, XU, SHEN));
        mingShenGong.add(mingShenGong(SI, STR_3, HAI, YOU));
        mingShenGong.add(mingShenGong(SI, STR_4, ZI, XU));
        mingShenGong.add(mingShenGong(SI, STR_5, CHOU, HAI));
        mingShenGong.add(mingShenGong(SI, STR_6, YIN, ZI));
        mingShenGong.add(mingShenGong(SI, STR_7, MAO, CHOU));
        mingShenGong.add(mingShenGong(SI, STR_8, CHEN, YIN));
        mingShenGong.add(mingShenGong(SI, STR_10, WU_ZHI, CHEN));
        mingShenGong.add(mingShenGong(SI, STR_11, WU_ZHI, SI));
        mingShenGong.add(mingShenGong(SI, STR_12, SHEN, WU_ZHI));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_1, SHEN, SHEN));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_2, YOU, YOU));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_3, XU, XU));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_4, HAI, HAI));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_5, ZI, ZI));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_6, CHOU, CHOU));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_7, YIN, YIN));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_8, MAO, MAO));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_9, CHEN, CHEN));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_10, SI, SI));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_11, WU_ZHI, WU_ZHI));
        mingShenGong.add(mingShenGong(WU_ZHI, STR_12, WEI, WEI));
        mingShenGong.add(mingShenGong(WEI, STR_1, WEI, YOU));
        mingShenGong.add(mingShenGong(WEI, STR_2, SHEN, XU));
        mingShenGong.add(mingShenGong(WEI, STR_3, YOU, HAI));
        mingShenGong.add(mingShenGong(WEI, STR_4, XU, ZI));
        mingShenGong.add(mingShenGong(WEI, STR_5, HAI, CHOU));
        mingShenGong.add(mingShenGong(WEI, STR_6, ZI, YIN));
        mingShenGong.add(mingShenGong(WEI, STR_7, CHOU, MAO));
        mingShenGong.add(mingShenGong(WEI, STR_8, YIN, CHEN));
        mingShenGong.add(mingShenGong(WEI, STR_9, MAO, SI));
        mingShenGong.add(mingShenGong(WEI, STR_10, CHEN, WU_ZHI));
        mingShenGong.add(mingShenGong(WEI, STR_11, SI, WEI));
        mingShenGong.add(mingShenGong(WEI, STR_12, WU_ZHI, SHEN));
        mingShenGong.add(mingShenGong(SHEN, STR_1, WU_ZHI, XU));
        mingShenGong.add(mingShenGong(SHEN, STR_2, WEI, HAI));
        mingShenGong.add(mingShenGong(SHEN, STR_3, SHEN, ZI));
        mingShenGong.add(mingShenGong(SHEN, STR_4, YOU, CHOU));
        mingShenGong.add(mingShenGong(SHEN, STR_5, XU, YIN));
        mingShenGong.add(mingShenGong(SHEN, STR_6, HAI, MAO));
        mingShenGong.add(mingShenGong(SHEN, STR_7, ZI, CHEN));
        mingShenGong.add(mingShenGong(SHEN, STR_8, CHOU, SI));
        mingShenGong.add(mingShenGong(SHEN, STR_9, YIN, WU_ZHI));
        mingShenGong.add(mingShenGong(SHEN, STR_10, MAO, WEI));
        mingShenGong.add(mingShenGong(SHEN, STR_11, CHEN, SHEN));
        mingShenGong.add(mingShenGong(SHEN, STR_12, SI, YOU));
        mingShenGong.add(mingShenGong(YOU, STR_1, SI, HAI));
        mingShenGong.add(mingShenGong(YOU, STR_2, WU_ZHI, ZI));
        mingShenGong.add(mingShenGong(YOU, STR_3, WEI, CHOU));
        mingShenGong.add(mingShenGong(YOU, STR_4, SHEN, YIN));
        mingShenGong.add(mingShenGong(YOU, STR_5, YOU, MAO));
        mingShenGong.add(mingShenGong(YOU, STR_6, XU, CHEN));
        mingShenGong.add(mingShenGong(YOU, STR_7, HAI, SI));
        mingShenGong.add(mingShenGong(YOU, STR_8, ZI, WU_ZHI));
        mingShenGong.add(mingShenGong(YOU, STR_9, CHOU, WEI));
        mingShenGong.add(mingShenGong(YOU, STR_10, YIN, SHEN));
        mingShenGong.add(mingShenGong(YOU, STR_11, MAO, YOU));
        mingShenGong.add(mingShenGong(YOU, STR_12, CHEN, XU));
        mingShenGong.add(mingShenGong(XU, STR_1, CHEN, ZI));
        mingShenGong.add(mingShenGong(XU, STR_2, SI, CHOU));
        mingShenGong.add(mingShenGong(XU, STR_3, WU_ZHI, YIN));
        mingShenGong.add(mingShenGong(XU, STR_4, WEI, MAO));
        mingShenGong.add(mingShenGong(XU, STR_5, SHEN, CHEN));
        mingShenGong.add(mingShenGong(XU, STR_6, YOU, SI));
        mingShenGong.add(mingShenGong(XU, STR_7, XU, WU_ZHI));
        mingShenGong.add(mingShenGong(XU, STR_8, HAI, WEI));
        mingShenGong.add(mingShenGong(XU, STR_9, ZI, SHEN));
        mingShenGong.add(mingShenGong(XU, STR_10, CHOU, YOU));
        mingShenGong.add(mingShenGong(XU, STR_11, YIN, XU));
        mingShenGong.add(mingShenGong(XU, STR_12, MAO, HAI));
        mingShenGong.add(mingShenGong(HAI, STR_1, MAO, CHOU));
        mingShenGong.add(mingShenGong(HAI, STR_2, CHEN, YIN));
        mingShenGong.add(mingShenGong(HAI, STR_3, SI, MAO));
        mingShenGong.add(mingShenGong(HAI, STR_4, WU_ZHI, CHEN));
        mingShenGong.add(mingShenGong(HAI, STR_5, WEI, SI));
        mingShenGong.add(mingShenGong(HAI, STR_6, SHEN, WU_ZHI));
        mingShenGong.add(mingShenGong(HAI, STR_7, YOU, WEI));
        mingShenGong.add(mingShenGong(HAI, STR_8, XU, SHEN));
        mingShenGong.add(mingShenGong(HAI, STR_9, HAI, YOU));
        mingShenGong.add(mingShenGong(HAI, STR_10, ZI, XU));
        mingShenGong.add(mingShenGong(HAI, STR_11, CHOU, HAI));
        mingShenGong.add(mingShenGong(HAI, STR_12, YIN, ZI));
        mingShenGong.add(mingShenGong(SI, STR_9, SI, MAO));


        /* ----- gong_12：定十二宫，共 12 条 ----- */
        gong12.add(palace12(ZI, HAI, XU, YOU, SHEN, WEI, WU_ZHI, SI, CHEN, MAO, YIN, CHOU));
        gong12.add(palace12(CHOU, ZI, HAI, XU, YOU, SHEN, WEI, WU_ZHI, SI, CHEN, MAO, YIN));
        gong12.add(palace12(YIN, CHOU, ZI, HAI, XU, YOU, SHEN, WEI, WU_ZHI, SI, CHEN, MAO));
        gong12.add(palace12(CHEN, MAO, YIN, CHOU, ZI, HAI, XU, YOU, SHEN, WEI, WU_ZHI, SI));
        gong12.add(palace12(SI, CHEN, MAO, YIN, CHOU, ZI, HAI, XU, YOU, SHEN, WEI, WU_ZHI));
        gong12.add(palace12(WU_ZHI, SI, CHEN, MAO, YIN, CHOU, ZI, HAI, XU, YOU, SHEN, WEI));
        gong12.add(palace12(WEI, WU_ZHI, SI, CHEN, MAO, YIN, CHOU, ZI, HAI, XU, YOU, SHEN));
        gong12.add(palace12(SHEN, WEI, WU_ZHI, SI, CHEN, MAO, YIN, CHOU, ZI, HAI, XU, YOU));
        gong12.add(palace12(MAO, YIN, CHOU, ZI, HAI, XU, YOU, SHEN, WEI, WU_ZHI, SI, CHEN));
        gong12.add(palace12(YOU, SHEN, WEI, WU_ZHI, SI, CHEN, MAO, YIN, CHOU, ZI, HAI, XU));
        gong12.add(palace12(XU, YOU, SHEN, WEI, WU_ZHI, SI, CHEN, MAO, YIN, CHOU, ZI, HAI));
        gong12.add(palace12(HAI, XU, YOU, SHEN, WEI, WU_ZHI, SI, CHEN, MAO, YIN, CHOU, ZI));


        /* ----- nian_gan_gong_12：年干定十二宫天干，共 10 条 ----- */
        nianGanGong12.add(yearHPalace12(JIA, BING, DING, BING, DING, WU_GAN, JI, GENG, XIN, REN, GUI, JIA, YI));
        nianGanGong12.add(yearHPalace12(JI, BING, DING, BING, DING, WU_GAN, JI, GENG, XIN, REN, GUI, JIA, YI));
        nianGanGong12.add(yearHPalace12(YI, WU_GAN, JI, WU_GAN, JI, GENG, XIN, REN, GUI, JIA, YI, BING, DING));
        nianGanGong12.add(yearHPalace12(GENG, WU_GAN, JI, WU_GAN, JI, GENG, XIN, REN, GUI, JIA, YI, BING, DING));
        nianGanGong12.add(yearHPalace12(BING, GENG, XIN, GENG, XIN, REN, GUI, JIA, YI, BING, DING, WU_GAN, JI));
        nianGanGong12.add(yearHPalace12(XIN, GENG, XIN, GENG, XIN, REN, GUI, JIA, YI, BING, DING, WU_GAN, JI));
        nianGanGong12.add(yearHPalace12(DING, REN, GUI, REN, GUI, JIA, YI, BING, DING, WU_GAN, JI, GENG, XIN));
        nianGanGong12.add(yearHPalace12(REN, REN, GUI, REN, GUI, JIA, YI, BING, DING, WU_GAN, JI, GENG, XIN));
        nianGanGong12.add(yearHPalace12(WU_GAN, JIA, YI, JIA, YI, BING, DING, WU_GAN, JI, GENG, XIN, REN, GUI));
        nianGanGong12.add(yearHPalace12(GUI, JIA, YI, JIA, YI, BING, DING, WU_GAN, JI, GENG, XIN, REN, GUI));


        /* ----- wu_xing_ju：定五行局，共 120 条 ----- */
        wuXingJu.add(fiveElement(ZI, JIA, SHUI_ER_JU));
        wuXingJu.add(fiveElement(ZI, JI, SHUI_ER_JU));
        wuXingJu.add(fiveElement(CHOU, JIA, SHUI_ER_JU));
        wuXingJu.add(fiveElement(CHOU, JI, SHUI_ER_JU));
        wuXingJu.add(fiveElement(ZI, YI, HUO_LIU_JU));
        wuXingJu.add(fiveElement(ZI, GENG, HUO_LIU_JU));
        wuXingJu.add(fiveElement(CHOU, YI, HUO_LIU_JU));
        wuXingJu.add(fiveElement(CHOU, GENG, HUO_LIU_JU));
        wuXingJu.add(fiveElement(ZI, BING, TU_WU_JU));
        wuXingJu.add(fiveElement(ZI, XIN, TU_WU_JU));
        wuXingJu.add(fiveElement(CHOU, BING, TU_WU_JU));
        wuXingJu.add(fiveElement(CHOU, XIN, TU_WU_JU));
        wuXingJu.add(fiveElement(ZI, DING, MU_SAN_JU));
        wuXingJu.add(fiveElement(ZI, REN, MU_SAN_JU));
        wuXingJu.add(fiveElement(CHOU, DING, MU_SAN_JU));
        wuXingJu.add(fiveElement(CHOU, REN, MU_SAN_JU));
        wuXingJu.add(fiveElement(ZI, WU_GAN, JIN_SI_JU));
        wuXingJu.add(fiveElement(ZI, GUI, JIN_SI_JU));
        wuXingJu.add(fiveElement(CHOU, WU_GAN, JIN_SI_JU));
        wuXingJu.add(fiveElement(CHOU, GUI, JIN_SI_JU));
        wuXingJu.add(fiveElement(YIN, JIA, HUO_LIU_JU));
        wuXingJu.add(fiveElement(YIN, JI, HUO_LIU_JU));
        wuXingJu.add(fiveElement(MAO, JIA, HUO_LIU_JU));
        wuXingJu.add(fiveElement(MAO, JI, HUO_LIU_JU));
        wuXingJu.add(fiveElement(YIN, YI, TU_WU_JU));
        wuXingJu.add(fiveElement(YIN, GENG, TU_WU_JU));
        wuXingJu.add(fiveElement(MAO, YI, TU_WU_JU));
        wuXingJu.add(fiveElement(MAO, GENG, TU_WU_JU));
        wuXingJu.add(fiveElement(YIN, BING, MU_SAN_JU));
        wuXingJu.add(fiveElement(YIN, XIN, MU_SAN_JU));
        wuXingJu.add(fiveElement(MAO, BING, MU_SAN_JU));
        wuXingJu.add(fiveElement(MAO, XIN, MU_SAN_JU));
        wuXingJu.add(fiveElement(YIN, DING, JIN_SI_JU));
        wuXingJu.add(fiveElement(YIN, REN, JIN_SI_JU));
        wuXingJu.add(fiveElement(MAO, DING, JIN_SI_JU));
        wuXingJu.add(fiveElement(MAO, REN, JIN_SI_JU));
        wuXingJu.add(fiveElement(YIN, WU_GAN, SHUI_ER_JU));
        wuXingJu.add(fiveElement(YIN, GUI, SHUI_ER_JU));
        wuXingJu.add(fiveElement(MAO, WU_GAN, SHUI_ER_JU));
        wuXingJu.add(fiveElement(MAO, GUI, SHUI_ER_JU));
        wuXingJu.add(fiveElement(CHEN, JIA, MU_SAN_JU));
        wuXingJu.add(fiveElement(CHEN, JI, MU_SAN_JU));
        wuXingJu.add(fiveElement(SI, JIA, MU_SAN_JU));
        wuXingJu.add(fiveElement(SI, JI, MU_SAN_JU));
        wuXingJu.add(fiveElement(CHEN, YI, JIN_SI_JU));
        wuXingJu.add(fiveElement(CHEN, GENG, JIN_SI_JU));
        wuXingJu.add(fiveElement(SI, YI, JIN_SI_JU));
        wuXingJu.add(fiveElement(SI, GENG, JIN_SI_JU));
        wuXingJu.add(fiveElement(CHEN, BING, SHUI_ER_JU));
        wuXingJu.add(fiveElement(CHEN, XIN, SHUI_ER_JU));
        wuXingJu.add(fiveElement(SI, BING, SHUI_ER_JU));
        wuXingJu.add(fiveElement(SI, XIN, SHUI_ER_JU));
        wuXingJu.add(fiveElement(CHEN, DING, HUO_LIU_JU));
        wuXingJu.add(fiveElement(CHEN, REN, HUO_LIU_JU));
        wuXingJu.add(fiveElement(SI, DING, HUO_LIU_JU));
        wuXingJu.add(fiveElement(SI, REN, HUO_LIU_JU));
        wuXingJu.add(fiveElement(CHEN, WU_GAN, TU_WU_JU));
        wuXingJu.add(fiveElement(CHEN, GUI, TU_WU_JU));
        wuXingJu.add(fiveElement(SI, WU_GAN, TU_WU_JU));
        wuXingJu.add(fiveElement(SI, GUI, TU_WU_JU));
        wuXingJu.add(fiveElement(WU_ZHI, JIA, TU_WU_JU));
        wuXingJu.add(fiveElement(WU_ZHI, JI, TU_WU_JU));
        wuXingJu.add(fiveElement(WEI, JIA, TU_WU_JU));
        wuXingJu.add(fiveElement(WEI, JI, TU_WU_JU));
        wuXingJu.add(fiveElement(WU_ZHI, YI, MU_SAN_JU));
        wuXingJu.add(fiveElement(WU_ZHI, GENG, MU_SAN_JU));
        wuXingJu.add(fiveElement(WEI, YI, MU_SAN_JU));
        wuXingJu.add(fiveElement(WEI, GENG, MU_SAN_JU));
        wuXingJu.add(fiveElement(WU_ZHI, BING, JIN_SI_JU));
        wuXingJu.add(fiveElement(WU_ZHI, XIN, JIN_SI_JU));
        wuXingJu.add(fiveElement(WEI, BING, JIN_SI_JU));
        wuXingJu.add(fiveElement(WEI, XIN, JIN_SI_JU));
        wuXingJu.add(fiveElement(WU_ZHI, DING, SHUI_ER_JU));
        wuXingJu.add(fiveElement(WU_ZHI, REN, SHUI_ER_JU));
        wuXingJu.add(fiveElement(WEI, DING, SHUI_ER_JU));
        wuXingJu.add(fiveElement(WEI, REN, SHUI_ER_JU));
        wuXingJu.add(fiveElement(WU_ZHI, WU_GAN, HUO_LIU_JU));
        wuXingJu.add(fiveElement(WU_ZHI, GUI, HUO_LIU_JU));
        wuXingJu.add(fiveElement(WEI, WU_GAN, HUO_LIU_JU));
        wuXingJu.add(fiveElement(WEI, GUI, HUO_LIU_JU));
        wuXingJu.add(fiveElement(SHEN, JIA, JIN_SI_JU));
        wuXingJu.add(fiveElement(SHEN, JI, JIN_SI_JU));
        wuXingJu.add(fiveElement(YOU, JIA, JIN_SI_JU));
        wuXingJu.add(fiveElement(YOU, JI, JIN_SI_JU));
        wuXingJu.add(fiveElement(SHEN, YI, SHUI_ER_JU));
        wuXingJu.add(fiveElement(SHEN, GENG, SHUI_ER_JU));
        wuXingJu.add(fiveElement(YOU, YI, SHUI_ER_JU));
        wuXingJu.add(fiveElement(YOU, GENG, SHUI_ER_JU));
        wuXingJu.add(fiveElement(SHEN, BING, HUO_LIU_JU));
        wuXingJu.add(fiveElement(SHEN, XIN, HUO_LIU_JU));
        wuXingJu.add(fiveElement(YOU, BING, HUO_LIU_JU));
        wuXingJu.add(fiveElement(YOU, XIN, HUO_LIU_JU));
        wuXingJu.add(fiveElement(SHEN, DING, TU_WU_JU));
        wuXingJu.add(fiveElement(SHEN, REN, TU_WU_JU));
        wuXingJu.add(fiveElement(SHEN, WU_GAN, MU_SAN_JU));
        wuXingJu.add(fiveElement(SHEN, GUI, MU_SAN_JU));
        wuXingJu.add(fiveElement(YOU, WU_GAN, MU_SAN_JU));
        wuXingJu.add(fiveElement(YOU, GUI, MU_SAN_JU));
        wuXingJu.add(fiveElement(YOU, DING, TU_WU_JU));
        wuXingJu.add(fiveElement(YOU, REN, TU_WU_JU));
        wuXingJu.add(fiveElement(XU, JIA, HUO_LIU_JU));
        wuXingJu.add(fiveElement(XU, JI, HUO_LIU_JU));
        wuXingJu.add(fiveElement(HAI, JIA, HUO_LIU_JU));
        wuXingJu.add(fiveElement(HAI, JI, HUO_LIU_JU));
        wuXingJu.add(fiveElement(XU, YI, TU_WU_JU));
        wuXingJu.add(fiveElement(XU, GENG, TU_WU_JU));
        wuXingJu.add(fiveElement(HAI, YI, TU_WU_JU));
        wuXingJu.add(fiveElement(HAI, GENG, TU_WU_JU));
        wuXingJu.add(fiveElement(XU, BING, MU_SAN_JU));
        wuXingJu.add(fiveElement(XU, XIN, MU_SAN_JU));
        wuXingJu.add(fiveElement(HAI, BING, MU_SAN_JU));
        wuXingJu.add(fiveElement(HAI, XIN, MU_SAN_JU));
        wuXingJu.add(fiveElement(XU, DING, JIN_SI_JU));
        wuXingJu.add(fiveElement(XU, REN, JIN_SI_JU));
        wuXingJu.add(fiveElement(HAI, DING, JIN_SI_JU));
        wuXingJu.add(fiveElement(HAI, REN, JIN_SI_JU));
        wuXingJu.add(fiveElement(XU, WU_GAN, SHUI_ER_JU));
        wuXingJu.add(fiveElement(XU, GUI, SHUI_ER_JU));
        wuXingJu.add(fiveElement(HAI, WU_GAN, SHUI_ER_JU));
        wuXingJu.add(fiveElement(HAI, GUI, SHUI_ER_JU));


        /* ----- zi_wei_xing：定紫微星，共 5 条 ----- */
        ziWeiXing.add(decideSps(SHUI_ER_JU, CHOU, YIN, YIN, MAO, MAO, CHEN, CHEN, SI, SI, WU_ZHI, WU_ZHI, WEI, WEI, SHEN, SHEN, YOU, YOU, XU, XU, HAI, HAI, ZI, ZI, CHOU, CHOU, YIN, YIN, MAO, MAO, CHEN));
        ziWeiXing.add(decideSps(MU_SAN_JU, CHEN, CHOU, YIN, SI, YIN, MAO, WU_ZHI, MAO, CHEN, WEI, CHEN, SI, SHEN, SI, WU_ZHI, YOU, WU_ZHI, WEI, XU, WEI, SHEN, HAI, SHEN, YOU, ZI, YOU, XU, CHOU, XU, HAI));
        ziWeiXing.add(decideSps(JIN_SI_JU, HAI, CHEN, CHOU, YIN, ZI, SI, YIN, MAO, CHOU, WU_ZHI, MAO, CHEN, YIN, WEI, CHEN, SI, MAO, SHEN, SI, WU_ZHI, CHEN, YOU, WU_ZHI, WEI, SI, XU, WEI, SHEN, WU_ZHI, HAI));
        ziWeiXing.add(decideSps(TU_WU_JU, WU_ZHI, HAI, CHEN, CHOU, YIN, WEI, ZI, SI, YIN, MAO, SHEN, CHOU, WU_ZHI, MAO, CHEN, YOU, YIN, WEI, CHEN, SI, XU, MAO, SHEN, SI, WU_ZHI, HAI, CHEN, YOU, WU_ZHI, WEI));
        ziWeiXing.add(decideSps(HUO_LIU_JU, YOU, WU_ZHI, HAI, CHEN, CHOU, YIN, XU, WEI, ZI, SI, YIN, MAO, HAI, SHEN, CHOU, WU_ZHI, MAO, CHEN, ZI, YOU, YIN, WEI, CHEN, SI, CHOU, XU, MAO, SHEN, SI, WU_ZHI));


        /* ----- zi_wei_stars：安紫微诸星表，共 12 条 ----- */
        ziWeiStars.add(spsStars(ZI, HAI, YOU, SHEN, WEI, CHEN, CHEN));
        ziWeiStars.add(spsStars(CHOU, ZI, XU, YOU, SHEN, SI, MAO));
        ziWeiStars.add(spsStars(YIN, CHOU, HAI, XU, YOU, WU_ZHI, YIN));
        ziWeiStars.add(spsStars(MAO, YIN, ZI, HAI, XU, WEI, CHOU));
        ziWeiStars.add(spsStars(CHEN, MAO, CHOU, ZI, HAI, SHEN, ZI));
        ziWeiStars.add(spsStars(SI, CHEN, YIN, CHOU, ZI, YOU, HAI));
        ziWeiStars.add(spsStars(WU_ZHI, SI, MAO, YIN, CHOU, XU, XU));
        ziWeiStars.add(spsStars(WEI, WU_ZHI, CHEN, MAO, YIN, HAI, YOU));
        ziWeiStars.add(spsStars(SHEN, WEI, SI, CHEN, MAO, ZI, SHEN));
        ziWeiStars.add(spsStars(YOU, SHEN, WU_ZHI, SI, CHEN, CHOU, WEI));
        ziWeiStars.add(spsStars(XU, YOU, WEI, WU_ZHI, SI, YIN, WU_ZHI));
        ziWeiStars.add(spsStars(HAI, XU, SHEN, WEI, WU_ZHI, MAO, SI));


        /* ----- tian_fu_stars：安天府诸星表，共 12 条 ----- */
        tianFuStars.add(tianFuStars(ZI, CHOU, YIN, MAO, CHEN, SI, WU_ZHI, XU));
        tianFuStars.add(tianFuStars(CHOU, YIN, MAO, CHEN, SI, WU_ZHI, WEI, HAI));
        tianFuStars.add(tianFuStars(YIN, MAO, CHEN, SI, WU_ZHI, WEI, SHEN, ZI));
        tianFuStars.add(tianFuStars(MAO, CHEN, SI, WU_ZHI, WEI, SHEN, YOU, CHOU));
        tianFuStars.add(tianFuStars(CHEN, SI, WU_ZHI, WEI, SHEN, YOU, XU, YIN));
        tianFuStars.add(tianFuStars(SI, WU_ZHI, WEI, SHEN, YOU, XU, HAI, MAO));
        tianFuStars.add(tianFuStars(WU_ZHI, WEI, SHEN, YOU, XU, HAI, ZI, CHEN));
        tianFuStars.add(tianFuStars(WEI, SHEN, YOU, XU, HAI, ZI, CHOU, SI));
        tianFuStars.add(tianFuStars(SHEN, YOU, XU, HAI, ZI, CHOU, YIN, WU_ZHI));
        tianFuStars.add(tianFuStars(YOU, XU, HAI, ZI, CHOU, YIN, MAO, WEI));
        tianFuStars.add(tianFuStars(XU, HAI, ZI, CHOU, YIN, MAO, CHEN, SHEN));
        tianFuStars.add(tianFuStars(HAI, ZI, CHOU, YIN, MAO, CHEN, SI, YOU));


        /* ----- sheng_shi_stars：生时（生时+年支）定诸星，共 144 条 ----- */
        shengShiStars.add(hourStars(ZI, YIN, XU, CHEN, CHOU, MAO, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(ZI, WU_ZHI, XU, CHEN, CHOU, MAO, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(ZI, XU, XU, CHEN, CHOU, MAO, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(ZI, SHEN, XU, CHEN, YIN, XU, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(ZI, ZI, XU, CHEN, YIN, XU, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(ZI, CHEN, XU, CHEN, YIN, XU, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(ZI, SI, XU, CHEN, MAO, XU, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(ZI, YOU, XU, CHEN, MAO, XU, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(ZI, CHOU, XU, CHEN, MAO, XU, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(ZI, HAI, XU, CHEN, YOU, XU, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(ZI, MAO, XU, CHEN, YOU, XU, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(ZI, WEI, XU, CHEN, YOU, XU, HAI, HAI, WU_ZHI, YIN));
        shengShiStars.add(hourStars(CHOU, YIN, YOU, SI, YIN, CHEN, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(CHOU, WU_ZHI, YOU, SI, YIN, CHEN, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(CHOU, XU, YOU, SI, YIN, CHEN, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(CHOU, SHEN, YOU, SI, MAO, HAI, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(CHOU, CHEN, YOU, SI, MAO, HAI, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(CHOU, SI, YOU, SI, CHEN, HAI, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(CHOU, YOU, YOU, SI, CHEN, HAI, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(CHOU, CHOU, YOU, SI, CHEN, HAI, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(CHOU, HAI, YOU, SI, XU, HAI, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(CHOU, MAO, YOU, SI, XU, HAI, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(CHOU, WEI, YOU, SI, XU, HAI, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(CHOU, ZI, YOU, SI, MAO, HAI, ZI, XU, WEI, MAO));
        shengShiStars.add(hourStars(YIN, YIN, SHEN, WU_ZHI, MAO, SI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(YIN, WU_ZHI, SHEN, WU_ZHI, MAO, SI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(YIN, XU, SHEN, WU_ZHI, MAO, SI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(YIN, SHEN, SHEN, WU_ZHI, CHEN, ZI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(YIN, ZI, SHEN, WU_ZHI, CHEN, ZI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(YIN, CHEN, SHEN, WU_ZHI, CHEN, ZI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(YIN, SI, SHEN, WU_ZHI, SI, ZI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(YIN, YOU, SHEN, WU_ZHI, SI, ZI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(YIN, CHOU, SHEN, WU_ZHI, SI, ZI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(YIN, HAI, SHEN, WU_ZHI, HAI, ZI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(YIN, WEI, SHEN, WU_ZHI, HAI, ZI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(YIN, MAO, SHEN, WU_ZHI, HAI, ZI, CHOU, YOU, SHEN, CHEN));
        shengShiStars.add(hourStars(MAO, YIN, WEI, WEI, CHEN, WU_ZHI, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(MAO, WU_ZHI, WEI, WEI, CHEN, WU_ZHI, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(MAO, XU, WEI, WEI, CHEN, WU_ZHI, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(MAO, SHEN, WEI, WEI, SI, CHOU, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(MAO, ZI, WEI, WEI, SI, CHOU, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(MAO, CHEN, WEI, WEI, SI, CHOU, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(MAO, SI, WEI, WEI, WU_ZHI, CHOU, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(MAO, YOU, WEI, WEI, WU_ZHI, CHOU, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(MAO, CHOU, WEI, WEI, WU_ZHI, CHOU, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(MAO, HAI, WEI, WEI, ZI, CHOU, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(MAO, MAO, WEI, WEI, ZI, CHOU, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(MAO, WEI, WEI, WEI, ZI, CHOU, YIN, SHEN, YOU, SI));
        shengShiStars.add(hourStars(CHEN, YIN, WU_ZHI, SHEN, SI, WEI, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(CHEN, WU_ZHI, WU_ZHI, SHEN, SI, WEI, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(CHEN, XU, WU_ZHI, SHEN, SI, WEI, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(CHEN, SHEN, WU_ZHI, SHEN, WU_ZHI, YIN, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(CHEN, ZI, WU_ZHI, SHEN, WU_ZHI, YIN, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(CHEN, CHEN, WU_ZHI, SHEN, WU_ZHI, YIN, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(CHEN, SI, WU_ZHI, SHEN, WEI, YIN, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(CHEN, YOU, WU_ZHI, SHEN, WEI, YIN, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(CHEN, CHOU, WU_ZHI, SHEN, WEI, YIN, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(CHEN, HAI, WU_ZHI, SHEN, CHOU, YIN, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(CHEN, MAO, WU_ZHI, SHEN, CHOU, YIN, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(CHEN, WEI, WU_ZHI, SHEN, CHOU, YIN, MAO, WEI, XU, WU_ZHI));
        shengShiStars.add(hourStars(SI, YIN, SI, YOU, WU_ZHI, SHEN, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(SI, WU_ZHI, SI, YOU, WU_ZHI, SHEN, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(SI, XU, SI, YOU, WU_ZHI, SHEN, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(SI, SHEN, SI, YOU, WEI, MAO, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(SI, ZI, SI, YOU, WEI, MAO, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(SI, CHEN, SI, YOU, WEI, MAO, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(SI, SI, SI, YOU, SHEN, MAO, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(SI, YOU, SI, YOU, SHEN, MAO, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(SI, CHOU, SI, YOU, SHEN, MAO, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(SI, HAI, SI, YOU, YIN, MAO, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(SI, MAO, SI, YOU, YIN, MAO, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(SI, WEI, SI, YOU, YIN, MAO, CHEN, WU_ZHI, HAI, WEI));
        shengShiStars.add(hourStars(WU_ZHI, YIN, CHEN, XU, WEI, YOU, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WU_ZHI, WU_ZHI, CHEN, XU, WEI, YOU, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WU_ZHI, XU, CHEN, XU, WEI, YOU, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WU_ZHI, SHEN, CHEN, XU, SHEN, CHEN, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WU_ZHI, ZI, CHEN, XU, SHEN, CHEN, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WU_ZHI, CHEN, CHEN, XU, SHEN, CHEN, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WU_ZHI, SI, CHEN, XU, YOU, CHEN, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WU_ZHI, YOU, CHEN, XU, YOU, CHEN, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WU_ZHI, CHOU, CHEN, XU, YOU, CHEN, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WU_ZHI, HAI, CHEN, XU, MAO, CHEN, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WU_ZHI, MAO, CHEN, XU, MAO, CHEN, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WU_ZHI, WEI, CHEN, XU, MAO, CHEN, SI, SI, ZI, SHEN));
        shengShiStars.add(hourStars(WEI, YIN, MAO, HAI, SHEN, XU, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(WEI, WU_ZHI, MAO, HAI, SHEN, XU, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(WEI, XU, MAO, HAI, SHEN, XU, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(WEI, SHEN, MAO, HAI, YOU, SI, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(WEI, ZI, MAO, HAI, YOU, SI, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(WEI, CHEN, MAO, HAI, YOU, SI, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(WEI, SI, MAO, HAI, XU, SI, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(WEI, YOU, MAO, HAI, XU, SI, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(WEI, CHOU, MAO, HAI, XU, SI, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(WEI, HAI, MAO, HAI, CHEN, SI, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(WEI, MAO, MAO, HAI, CHEN, SI, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(WEI, WEI, MAO, HAI, CHEN, SI, WU_ZHI, CHEN, CHOU, YOU));
        shengShiStars.add(hourStars(SHEN, YIN, YIN, ZI, YOU, HAI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(SHEN, WU_ZHI, YIN, ZI, YOU, HAI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(SHEN, XU, YIN, ZI, YOU, HAI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(SHEN, SHEN, YIN, ZI, XU, WU_ZHI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(SHEN, ZI, YIN, ZI, XU, WU_ZHI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(SHEN, CHEN, YIN, ZI, XU, WU_ZHI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(SHEN, SI, YIN, ZI, HAI, WU_ZHI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(SHEN, YOU, YIN, ZI, HAI, WU_ZHI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(SHEN, CHOU, YIN, ZI, HAI, WU_ZHI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(SHEN, HAI, YIN, ZI, SI, WU_ZHI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(SHEN, MAO, YIN, ZI, SI, WU_ZHI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(SHEN, WEI, YIN, ZI, SI, WU_ZHI, WEI, MAO, YIN, XU));
        shengShiStars.add(hourStars(YOU, YIN, CHOU, CHOU, XU, ZI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(YOU, WU_ZHI, CHOU, CHOU, XU, ZI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(YOU, XU, CHOU, CHOU, XU, ZI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(YOU, SHEN, CHOU, CHOU, HAI, WEI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(YOU, ZI, CHOU, CHOU, HAI, WEI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(YOU, CHEN, CHOU, CHOU, HAI, WEI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(YOU, SI, CHOU, CHOU, ZI, WEI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(YOU, YOU, CHOU, CHOU, ZI, WEI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(YOU, CHOU, CHOU, CHOU, ZI, WEI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(YOU, HAI, CHOU, CHOU, WU_ZHI, WEI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(YOU, MAO, CHOU, CHOU, WU_ZHI, WEI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(YOU, WEI, CHOU, CHOU, WU_ZHI, WEI, SHEN, YIN, MAO, HAI));
        shengShiStars.add(hourStars(XU, YIN, ZI, YIN, HAI, CHOU, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(XU, WU_ZHI, ZI, YIN, HAI, CHOU, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(XU, XU, ZI, YIN, HAI, CHOU, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(XU, SHEN, ZI, YIN, ZI, SHEN, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(XU, ZI, ZI, YIN, ZI, SHEN, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(XU, CHEN, ZI, YIN, ZI, SHEN, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(XU, SI, ZI, YIN, CHOU, SHEN, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(XU, YOU, ZI, YIN, CHOU, SHEN, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(XU, CHOU, ZI, YIN, CHOU, SHEN, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(XU, HAI, ZI, YIN, WEI, SHEN, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(XU, MAO, ZI, YIN, WEI, SHEN, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(XU, WEI, ZI, YIN, WEI, SHEN, YOU, CHOU, CHEN, ZI));
        shengShiStars.add(hourStars(HAI, YIN, HAI, MAO, ZI, YIN, XU, ZI, SI, CHOU));
        shengShiStars.add(hourStars(HAI, WU_ZHI, HAI, MAO, ZI, YIN, XU, ZI, SI, CHOU));
        shengShiStars.add(hourStars(HAI, XU, HAI, MAO, ZI, YIN, XU, ZI, SI, CHOU));
        shengShiStars.add(hourStars(HAI, SHEN, HAI, MAO, CHOU, YOU, XU, ZI, SI, CHOU));
        shengShiStars.add(hourStars(HAI, ZI, HAI, MAO, CHOU, YOU, XU, ZI, SI, CHOU));
        shengShiStars.add(hourStars(HAI, CHEN, HAI, MAO, CHOU, YOU, XU, ZI, SI, CHOU));
        shengShiStars.add(hourStars(HAI, SI, HAI, MAO, YIN, YOU, XU, ZI, SI, CHOU));
        shengShiStars.add(hourStars(HAI, YOU, HAI, MAO, YIN, YOU, XU, ZI, SI, CHOU));
        shengShiStars.add(hourStars(HAI, CHOU, HAI, MAO, YIN, YOU, XU, ZI, SI, CHOU));
        shengShiStars.add(hourStars(HAI, HAI, HAI, MAO, SHEN, YOU, XU, ZI, SI, CHOU));
        shengShiStars.add(hourStars(HAI, MAO, HAI, MAO, SHEN, YOU, XU, ZI, SI, CHOU));
        shengShiStars.add(hourStars(HAI, WEI, HAI, MAO, SHEN, YOU, XU, ZI, SI, CHOU));


        /* ----- sheng_yue_stars：生月定诸星，共 12 条 ----- */
        shengYueStars.add(monthStars(STR_1, CHEN, XU, YOU, CHOU, SI, XU, YIN));
        shengYueStars.add(monthStars(STR_2, SI, YOU, XU, YIN, SHEN, SI, ZI));
        shengYueStars.add(monthStars(STR_3, WU_ZHI, SHEN, HAI, MAO, YIN, CHEN, XU));
        shengYueStars.add(monthStars(STR_4, WEI, WEI, ZI, CHEN, HAI, YIN, SHEN));
        shengYueStars.add(monthStars(STR_5, SHEN, WU_ZHI, CHOU, SI, SI, WEI, WU_ZHI));
        shengYueStars.add(monthStars(STR_6, YOU, SI, YIN, WU_ZHI, SHEN, MAO, CHEN));
        shengYueStars.add(monthStars(STR_7, XU, CHEN, MAO, WEI, YIN, HAI, YIN));
        shengYueStars.add(monthStars(STR_8, HAI, MAO, CHEN, SHEN, HAI, WEI, ZI));
        shengYueStars.add(monthStars(STR_9, ZI, YIN, SI, YOU, SI, YIN, XU));
        shengYueStars.add(monthStars(STR_10, CHOU, CHOU, WU_ZHI, XU, SHEN, WU_ZHI, SHEN));
        shengYueStars.add(monthStars(STR_11, YIN, ZI, WEI, HAI, YIN, XU, WU_ZHI));
        shengYueStars.add(monthStars(STR_12, MAO, HAI, SHEN, ZI, HAI, YIN, CHEN));


        /* ----- nian_gan_stars：年干定诸星，共 10 条 ----- */
        nianGanStars.add(yearHStars(JIA, YIN, MAO, CHOU, CHOU, WEI, "廉贞", "破军", "武曲", "太阳", WEI, YOU, SI));
        nianGanStars.add(yearHStars(YI, MAO, CHEN, YIN, ZI, SHEN, "天机", "天梁", "紫微", "太阴", CHEN, SHEN, WU_ZHI));
        nianGanStars.add(yearHStars(BING, SI, WU_ZHI, CHEN, HAI, YOU, "天同", "天机", "文昌", "廉贞", SI, ZI, ZI));
        nianGanStars.add(yearHStars(DING, WU_ZHI, WEI, SI, HAI, YOU, "太阴", "天同", "天机", "巨门", YIN, HAI, SI));
        nianGanStars.add(yearHStars(WU_GAN, SI, WU_ZHI, CHEN, CHOU, WEI, "贪狼", "太阴", "右弼", "天机", MAO, MAO, WU_ZHI));
        nianGanStars.add(yearHStars(JI, WU_ZHI, WEI, SI, ZI, SHEN, "武曲", "贪狼", "天梁", "文曲", YOU, YIN, SHEN));
        nianGanStars.add(yearHStars(GENG, SHEN, YOU, WEI, CHOU, WEI, "太阳", "武曲", "太阴", "天同", HAI, WU_ZHI, YIN));
        nianGanStars.add(yearHStars(XIN, YOU, XU, SHEN, WU_ZHI, YIN, "巨门", "太阳", "文曲", "文昌", YOU, SI, WU_ZHI));
        nianGanStars.add(yearHStars(REN, HAI, ZI, XU, MAO, SI, "天梁", "紫微", "左辅", "武曲", XU, WU_ZHI, YOU));
        nianGanStars.add(yearHStars(GUI, ZI, CHOU, HAI, MAO, SI, "破军", "巨门", "太阴", "贪狼", WU_ZHI, SI, HAI));


        /* ----- nian_zhi_stars：年支定诸星，共 12 条 ----- */
        nianZhiStars.add(yearEStars(ZI, YIN, XU, WU_ZHI, WU_ZHI, CHEN, XU, MAO, YOU, YIN, XU, SHEN, SI, CHOU, SI, "命宫"));
        nianZhiStars.add(yearEStars(CHOU, HAI, YOU, SI, WEI, SI, YOU, YIN, SHEN, YIN, XU, YOU, CHOU, YIN, WU_ZHI, "父母"));
        nianZhiStars.add(yearEStars(YIN, SHEN, SHEN, CHEN, SHEN, WU_ZHI, SHEN, CHOU, WEI, SI, CHOU, XU, YOU, MAO, WEI, "福德"));
        nianZhiStars.add(yearEStars(MAO, SI, WEI, MAO, YOU, WEI, WEI, ZI, WU_ZHI, SI, CHOU, SI, SI, CHEN, SHEN, "田宅"));
        nianZhiStars.add(yearEStars(CHEN, YIN, WU_ZHI, YIN, XU, SHEN, WU_ZHI, HAI, SI, SI, CHOU, WU_ZHI, CHOU, SI, YOU, "事业"));
        nianZhiStars.add(yearEStars(SI, HAI, SI, CHOU, HAI, YOU, SI, XU, CHEN, SHEN, CHEN, WEI, YOU, WU_ZHI, XU, "奴仆"));
        nianZhiStars.add(yearEStars(WU_ZHI, SHEN, CHEN, ZI, ZI, XU, CHEN, YOU, MAO, SHEN, CHEN, YIN, SI, WEI, HAI, "迁移"));
        nianZhiStars.add(yearEStars(WEI, SI, MAO, HAI, CHOU, HAI, MAO, SHEN, YIN, SHEN, CHEN, MAO, CHOU, SHEN, ZI, "疾厄"));
        nianZhiStars.add(yearEStars(SHEN, YIN, YIN, XU, YIN, ZI, YIN, WEI, CHOU, HAI, WEI, CHEN, YOU, YOU, CHOU, "财帛"));
        nianZhiStars.add(yearEStars(YOU, HAI, CHOU, YOU, MAO, CHOU, CHOU, WU_ZHI, ZI, HAI, WEI, HAI, SI, XU, YIN, "子女"));
        nianZhiStars.add(yearEStars(XU, SHEN, ZI, SHEN, CHEN, YIN, ZI, SI, HAI, HAI, WEI, ZI, CHOU, HAI, MAO, "夫妻"));
        nianZhiStars.add(yearEStars(HAI, SI, HAI, WEI, SI, MAO, HAI, CHEN, XU, YIN, XU, CHOU, YOU, ZI, CHEN, "兄弟"));


        /* ----- qi_da_xian：起大限，共 20 条 ----- */
        qiDaXian.add(daXian(YANG_NAN, SHUI_ER_JU, "2-11", "112-121", "102-111", "92-101", "82-91", "72-81", "62-71", "52-61", "42-51", "32-41", "22-31", "12-21"));
        qiDaXian.add(daXian(YIN_NV, SHUI_ER_JU, "2-11", "112-121", "102-111", "92-101", "82-91", "72-81", "62-71", "52-61", "42-51", "32-41", "22-31", "12-21"));
        qiDaXian.add(daXian(YIN_NAN, SHUI_ER_JU, "2-11", "12-21", "22-31", "32-41", "42-51", "52-61", "62-71", "72-81", "82-91", "92-101", "102-111", "112-121"));
        qiDaXian.add(daXian(YANG_NV, SHUI_ER_JU, "2-11", "12-21", "22-31", "32-41", "42-51", "52-61", "62-71", "72-81", "82-91", "92-101", "102-111", "112-121"));
        qiDaXian.add(daXian(YANG_NAN, MU_SAN_JU, "3-12", "113-122", "103-112", "93-102", "83-92", "73-82", "63-72", "53-62", "43-52", "33-42", "23-32", "13-22"));
        qiDaXian.add(daXian(YIN_NV, MU_SAN_JU, "3-12", "113-122", "103-112", "93-102", "83-92", "73-82", "63-72", "53-62", "43-52", "33-42", "23-32", "13-22"));
        qiDaXian.add(daXian(YIN_NAN, MU_SAN_JU, "3-12", "13-22", "23-32", "33-42", "43-52", "53-62", "63-72", "73-82", "83-92", "93-102", "103-112", "113-122"));
        qiDaXian.add(daXian(YANG_NV, MU_SAN_JU, "3-12", "13-22", "23-32", "33-42", "43-52", "53-62", "63-72", "73-82", "83-92", "93-102", "103-112", "113-122"));
        qiDaXian.add(daXian(YANG_NAN, JIN_SI_JU, "4-13", "114-123", "104-113", "94-103", "84-93", "74-83", "64-73", "54-63", "44-53", "34-43", "24-33", "14-23"));
        qiDaXian.add(daXian(YIN_NV, JIN_SI_JU, "4-13", "114-123", "104-113", "94-103", "84-93", "74-83", "64-73", "54-63", "44-53", "34-43", "24-33", "14-23"));
        qiDaXian.add(daXian(YIN_NAN, JIN_SI_JU, "4-13", "14-23", "24-33", "34-43", "44-53", "54-63", "64-73", "74-83", "84-93", "94-103", "104-113", "114-123"));
        qiDaXian.add(daXian(YANG_NV, JIN_SI_JU, "4-13", "14-23", "24-33", "34-43", "44-53", "54-63", "64-73", "74-83", "84-93", "94-103", "104-113", "114-123"));
        qiDaXian.add(daXian(YANG_NAN, TU_WU_JU, "5-14", "115-124", "105-114", "95-104", "85-94", "75-84", "65-74", "55-64", "45-54", "35-44", "25-34", "15-24"));
        qiDaXian.add(daXian(YIN_NV, TU_WU_JU, "5-14", "115-124", "105-114", "95-104", "85-94", "75-84", "65-74", "55-64", "45-54", "35-44", "25-34", "15-24"));
        qiDaXian.add(daXian(YIN_NAN, TU_WU_JU, "5-14", "15-24", "25-34", "35-44", "45-54", "55-64", "65-74", "75-84", "85-94", "95-104", "105-114", "115-124"));
        qiDaXian.add(daXian(YANG_NV, TU_WU_JU, "5-14", "15-24", "25-34", "35-44", "45-54", "55-64", "65-74", "75-84", "85-94", "95-104", "105-114", "115-124"));
        qiDaXian.add(daXian(YANG_NAN, HUO_LIU_JU, "6-15", "116-125", "106-115", "96-105", "86-95", "76-85", "66-75", "56-65", "46-55", "36-45", "26-35", "16-25"));
        qiDaXian.add(daXian(YIN_NV, HUO_LIU_JU, "6-15", "116-125", "106-115", "96-105", "86-95", "76-85", "66-75", "56-65", "46-55", "36-45", "26-35", "16-25"));
        qiDaXian.add(daXian(YIN_NAN, HUO_LIU_JU, "6-15", "16-25", "26-35", "36-45", "46-55", "56-65", "66-75", "76-85", "86-95", "96-105", "106-115", "116-125"));
        qiDaXian.add(daXian(YANG_NV, HUO_LIU_JU, "6-15", "16-25", "26-35", "36-45", "46-55", "56-65", "66-75", "76-85", "86-95", "96-105", "106-115", "116-125"));


        /* ----- qi_xiao_xian：起小限，共 289 条 ----- */
        qiXiaoXian.add(xiaoXian(SHEN, NAN, YOU, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, CHEN, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(XU, NAN, CHEN, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(YIN, NV, CHEN, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, CHEN, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(XU, NV, CHEN, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, XU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, XU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, XU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, XU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(ZI, NV, XU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, XU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(SI, NAN, WEI, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, WEI, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, WEI, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(SI, NV, WEI, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(YOU, NV, WEI, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, WEI, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, CHOU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, CHOU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, CHOU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(HAI, NV, CHOU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(MAO, NV, CHOU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(WEI, NV, CHOU, "1,13,25,37,49,61,73,85,97,109"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, SI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, SI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(XU, NAN, SI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(YIN, NV, MAO, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, MAO, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(XU, NV, MAO, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, HAI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, HAI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, HAI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, YOU, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(ZI, NV, YOU, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, YOU, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(SI, NAN, SHEN, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, SHEN, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, SHEN, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(SI, NV, WU_ZHI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(YOU, NV, WU_ZHI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, WU_ZHI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, YIN, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, YIN, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, YIN, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(HAI, NV, ZI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(MAO, NV, ZI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(WEI, NV, ZI, "2,14,26,38,50,62,74,86,98,110"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, WU_ZHI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, WU_ZHI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(XU, NAN, WU_ZHI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(YIN, NV, YIN, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, YIN, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(XU, NV, YIN, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, ZI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, ZI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, ZI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, SHEN, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(ZI, NV, SHEN, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, SHEN, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(SI, NAN, YOU, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, YOU, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, YOU, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(SI, NV, SI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(YOU, NV, SI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, SI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, MAO, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, MAO, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, MAO, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(HAI, NV, HAI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(MAO, NV, HAI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(WEI, NV, HAI, "3,15,27,39,51,63,75,87,99,111"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, WEI, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, WEI, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(XU, NAN, WEI, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(YIN, NV, CHOU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, CHOU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(XU, NV, CHOU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, CHOU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, CHOU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, CHOU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, WEI, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(ZI, NV, WEI, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, WEI, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(SI, NAN, XU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, XU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, XU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(SI, NV, CHEN, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(YOU, NV, CHEN, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, CHEN, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, CHEN, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, CHEN, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, CHEN, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(HAI, NV, XU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(MAO, NV, XU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(WEI, NV, XU, "4,16,28,40,52,64,76,88,100,112"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, SHEN, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, SHEN, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(XU, NAN, SHEN, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(YIN, NV, ZI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, ZI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(XU, NV, ZI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, YIN, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, YIN, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, YIN, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, WU_ZHI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(ZI, NV, WU_ZHI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, WU_ZHI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(SI, NAN, HAI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, HAI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, HAI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(SI, NV, MAO, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(YOU, NV, MAO, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, MAO, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, SI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, SI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, SI, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(HAI, NV, YOU, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(MAO, NV, YOU, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(WEI, NV, YOU, "5,17,29,41,53,65,77,89,101,113"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, YOU, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, YOU, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(XU, NAN, YOU, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(YIN, NV, HAI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, HAI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(XU, NV, HAI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, MAO, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, MAO, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, MAO, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, SI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(ZI, NV, SI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, SI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(SI, NAN, ZI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, ZI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, ZI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(SI, NV, YIN, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(YOU, NV, YIN, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, YIN, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, WU_ZHI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, WU_ZHI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, WU_ZHI, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(HAI, NV, SHEN, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(MAO, NV, SHEN, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(WEI, NV, SHEN, "6,18,30,42,54,66,78,90,102,114"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, XU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, XU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(XU, NAN, XU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(YIN, NV, XU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, XU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(XU, NV, XU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, CHEN, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, CHEN, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, CHEN, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, CHEN, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(ZI, NV, CHEN, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, CHEN, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(SI, NAN, CHOU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, CHOU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, CHOU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(SI, NV, CHOU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(YOU, NV, CHOU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, CHOU, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, WEI, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, WEI, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, WEI, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(HAI, NV, WEI, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(MAO, NV, WEI, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(WEI, NV, WEI, "7,19,31,43,55,67,79,91,103,115"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, HAI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, HAI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(XU, NAN, HAI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(YIN, NV, YOU, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, YOU, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(XU, NV, YOU, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, SI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, SI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, SI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, MAO, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(ZI, NV, MAO, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, MAO, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(SI, NAN, YIN, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, YIN, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, YIN, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(SI, NV, ZI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(YOU, NV, ZI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, ZI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, SHEN, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, SHEN, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, SHEN, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(HAI, NV, WU_ZHI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(MAO, NV, WU_ZHI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(WEI, NV, WU_ZHI, "8,20,32,44,56,68,80,92,104,116"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, ZI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, ZI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(XU, NAN, ZI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(YIN, NV, SHEN, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, SHEN, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(XU, NV, SHEN, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, WU_ZHI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, WU_ZHI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, WU_ZHI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, YIN, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(ZI, NV, YIN, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, YIN, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(SI, NAN, MAO, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, MAO, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, MAO, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(SI, NV, HAI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(YOU, NV, HAI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, HAI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, YOU, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, YOU, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, YOU, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(HAI, NV, SI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(MAO, NV, SI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(WEI, NV, SI, "9,21,33,45,57,69,81,93,105,117"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, CHOU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, CHOU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(XU, NAN, CHOU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(YIN, NV, WEI, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, WEI, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(XU, NV, WEI, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, WEI, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, WEI, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, WEI, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, CHOU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(ZI, NV, CHOU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, CHOU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(SI, NAN, CHEN, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, CHEN, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, CHEN, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(SI, NV, XU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(YOU, NV, XU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, XU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, XU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, XU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, XU, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(HAI, NV, CHEN, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(MAO, NV, CHEN, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(WEI, NV, CHEN, "10,22,34,46,58,70,82,94,106,118"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, YIN, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, YIN, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(XU, NAN, YIN, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(YIN, NV, WU_ZHI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, WU_ZHI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(XU, NV, WU_ZHI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, SHEN, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, SHEN, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, SHEN, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, ZI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(ZI, NV, ZI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, ZI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(SI, NAN, SI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, SI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, SI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(SI, NV, YOU, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(YOU, NV, YOU, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, YOU, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, HAI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, HAI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, HAI, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(HAI, NV, MAO, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(MAO, NV, MAO, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(WEI, NV, MAO, "11,23,35,47,59,71,83,95,107,119"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, MAO, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NAN, MAO, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(XU, NAN, MAO, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(YIN, NV, SI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(WU_ZHI, NV, SI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(XU, NV, SI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(SHEN, NAN, YOU, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(ZI, NAN, YOU, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(CHEN, NAN, YOU, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(SHEN, NV, HAI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(ZI, NV, HAI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(CHEN, NV, HAI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(SI, NAN, WU_ZHI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(YOU, NAN, WU_ZHI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(CHOU, NAN, WU_ZHI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(SI, NV, SHEN, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(YOU, NV, SHEN, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(CHOU, NV, SHEN, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(HAI, NAN, ZI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(MAO, NAN, ZI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(WEI, NAN, ZI, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(HAI, NV, YIN, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(MAO, NV, YIN, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(WEI, NV, YIN, "12,24,36,48,60,72,84,96,108,120"));
        qiXiaoXian.add(xiaoXian(YIN, NAN, CHEN, "1,13,25,37,49,61,73,85,97,109"));
    }


    private static String nextId() {
        String id;
        do {
            id = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        } while (!USED_IDS.add(id));
        return id;
    }

    private static YearHPo yearH(String name, String yinYang, String wuXing, String location) {
        YearHPo po = new YearHPo();
        po.setId(nextId());
        po.setName(name);
        po.setYinYang(yinYang);
        po.setWuXing(wuXing);
        po.setLocation(location);
        return po;
    }

    private static MingShenGongPo mingShenGong(String shengShi, String shengYue, String mingGong, String shenGong) {
        MingShenGongPo po = new MingShenGongPo();
        po.setId(nextId());
        po.setShengShi(shengShi);
        po.setShengYue(shengYue);
        po.setMingGong(mingGong);
        po.setShenGong(shenGong);
        return po;
    }

    private static Palace12Po palace12(String mingGong, String xiongDi, String fuQi, String ziNv, String caiBo, String jie, String qianYi, String nuPu, String shiYe, String tianZhai, String fuDe, String fuMu) {
        Palace12Po po = new Palace12Po();
        po.setId(nextId());
        po.setMingGong(mingGong);
        po.setXiongDi(xiongDi);
        po.setFuQi(fuQi);
        po.setZiNv(ziNv);
        po.setCaiBo(caiBo);
        po.setJie(jie);
        po.setQianYi(qianYi);
        po.setNuPu(nuPu);
        po.setShiYe(shiYe);
        po.setTianZhai(tianZhai);
        po.setFuDe(fuDe);
        po.setFuMu(fuMu);
        return po;
    }

    private static YearHPalace12Po yearHPalace12(String nianGan, String zi, String chou, String yin, String mao, String chen, String si, String wu, String wei, String shen, String you, String xu, String hai) {
        YearHPalace12Po po = new YearHPalace12Po();
        po.setId(nextId());
        po.setNianGan(nianGan);
        po.setZi(zi);
        po.setChou(chou);
        po.setYin(yin);
        po.setMao(mao);
        po.setChen(chen);
        po.setSi(si);
        po.setWu(wu);
        po.setWei(wei);
        po.setShen(shen);
        po.setYou(you);
        po.setXu(xu);
        po.setHai(hai);
        return po;
    }

    private static FiveElementSetPo fiveElement(String mingGong, String nianGan, String fiveElementSet) {
        FiveElementSetPo po = new FiveElementSetPo();
        po.setId(nextId());
        po.setMingGong(mingGong);
        po.setNianGan(nianGan);
        po.setFiveElementSet(fiveElementSet);
        return po;
    }

    private static DecideSPSPo decideSps(String fiveElementSet, String chuYi, String chuEr, String chuSan, String chuSi, String chuWu, String chuLiu, String chuQi, String chuBa, String chuJiu, String chuShi, String shiYi, String shiEr, String shiSan, String shiSi, String shiWu, String shiLiu, String shiQi, String shiBa, String shiJiu, String erShi, String erYi, String erEr, String erSan, String erSi, String erWu, String erLiu, String erQi, String erBa, String erJiu, String sanShi) {
        DecideSPSPo po = new DecideSPSPo();
        po.setId(nextId());
        po.setFiveElementSet(fiveElementSet);
        po.setChuYi(chuYi);
        po.setChuEr(chuEr);
        po.setChuSan(chuSan);
        po.setChuSi(chuSi);
        po.setChuWu(chuWu);
        po.setChuLiu(chuLiu);
        po.setChuQi(chuQi);
        po.setChuBa(chuBa);
        po.setChuJiu(chuJiu);
        po.setChuShi(chuShi);
        po.setShiYi(shiYi);
        po.setShiEr(shiEr);
        po.setShiSan(shiSan);
        po.setShiSi(shiSi);
        po.setShiWu(shiWu);
        po.setShiLiu(shiLiu);
        po.setShiQi(shiQi);
        po.setShiBa(shiBa);
        po.setShiJiu(shiJiu);
        po.setErShi(erShi);
        po.setErYi(erYi);
        po.setErEr(erEr);
        po.setErSan(erSan);
        po.setErSi(erSi);
        po.setErWu(erWu);
        po.setErLiu(erLiu);
        po.setErQi(erQi);
        po.setErBa(erBa);
        po.setErJiu(erJiu);
        po.setSanShi(sanShi);
        return po;
    }

    private static SPSDecideStarsPo spsStars(String sps, String tianJi, String taiYang, String wuQu, String tianTong, String lianZhen, String tianFu) {
        SPSDecideStarsPo po = new SPSDecideStarsPo();
        po.setId(nextId());
        po.setSps(sps);
        po.setTianJi(tianJi);
        po.setTaiYang(taiYang);
        po.setWuQu(wuQu);
        po.setTianTong(tianTong);
        po.setLianZhen(lianZhen);
        po.setTianFu(tianFu);
        return po;
    }

    private static TianFuStarsPo tianFuStars(String tianFuDiZhi, String taiYin, String tanLang, String juMen, String tianXiang, String tianLiang, String qiSha, String poJun) {
        TianFuStarsPo po = new TianFuStarsPo();
        po.setId(nextId());
        po.setTianFuDiZhi(tianFuDiZhi);
        po.setTaiYin(taiYin);
        po.setTanLang(tanLang);
        po.setJuMen(juMen);
        po.setTianXiang(tianXiang);
        po.setTianLiang(tianLiang);
        po.setQiSha(qiSha);
        po.setPoJun(poJun);
        return po;
    }

    private static HourOfBirthStarsPo hourStars(String shiZhi, String nianZhi, String wenChang, String wenQu, String huoXing, String lingXing, String diJie, String diKong, String taiFu, String fengHao) {
        HourOfBirthStarsPo po = new HourOfBirthStarsPo();
        po.setId(nextId());
        po.setShiZhi(shiZhi);
        po.setNianZhi(nianZhi);
        po.setWenChang(wenChang);
        po.setWenQu(wenQu);
        po.setHuoXing(huoXing);
        po.setLingXing(lingXing);
        po.setDiJie(diJie);
        po.setDiKong(diKong);
        po.setTaiFu(taiFu);
        po.setFengHao(fengHao);
        return po;
    }

    private static MonthOfBirthStarsPo monthStars(String shengYue, String zuoFu, String youBi, String tianXing, String tianYao, String tianWu, String tianYue, String yinSha) {
        MonthOfBirthStarsPo po = new MonthOfBirthStarsPo();
        po.setId(nextId());
        po.setShengYue(shengYue);
        po.setZuoFu(zuoFu);
        po.setYouBi(youBi);
        po.setTianXing(tianXing);
        po.setTianYao(tianYao);
        po.setTianWu(tianWu);
        po.setTianYue(tianYue);
        po.setYinSha(yinSha);
        return po;
    }

    private static YearHStarsPo yearHStars(String nianGan, String luCun, String qingYang, String tuoLuo, String tianKui, String tianYue, String huaLu, String huaQuan, String huaKe, String huaJi, String tianGuan, String tianFu, String tianChu) {
        YearHStarsPo po = new YearHStarsPo();
        po.setId(nextId());
        po.setNianGan(nianGan);
        po.setLuCun(luCun);
        po.setQingYang(qingYang);
        po.setTuoLuo(tuoLuo);
        po.setTianKui(tianKui);
        po.setTianYue(tianYue);
        po.setHuaLu(huaLu);
        po.setHuaQuan(huaQuan);
        po.setHuaKe(huaKe);
        po.setHuaJi(huaJi);
        po.setTianGuan(tianGuan);
        po.setTianFu(tianFu);
        po.setTianChu(tianChu);
        return po;
    }

    private static YearEStarsPo yearEStars(String nianZhi, String tianMa, String jieShen, String tianKu, String tianXu, String longChi, String fengGe, String hongLuan, String tianXi, String guChen, String guaSu, String feiLian, String poSui, String tianKong, String yueDe, String tianCai) {
        YearEStarsPo po = new YearEStarsPo();
        po.setId(nextId());
        po.setNianZhi(nianZhi);
        po.setTianMa(tianMa);
        po.setJieShen(jieShen);
        po.setTianKu(tianKu);
        po.setTianXu(tianXu);
        po.setLongChi(longChi);
        po.setFengGe(fengGe);
        po.setHongLuan(hongLuan);
        po.setTianXi(tianXi);
        po.setGuChen(guChen);
        po.setGuaSu(guaSu);
        po.setFeiLian(feiLian);
        po.setPoSui(poSui);
        po.setTianKong(tianKong);
        po.setYueDe(yueDe);
        po.setTianCai(tianCai);
        return po;
    }

    private static StartMaximumLimitPo daXian(String sexAttribute, String fiveElementSet, String mingGong, String xiongDi, String fuQi, String ziNv, String caiBo, String jie, String qianYi, String nuPu, String shiYe, String tianZhai, String fuDe, String fuMu) {
        StartMaximumLimitPo po = new StartMaximumLimitPo();
        po.setId(nextId());
        po.setSexAttribute(sexAttribute);
        po.setFiveElementSet(fiveElementSet);
        po.setMingGong(mingGong);
        po.setXiongDi(xiongDi);
        po.setFuQi(fuQi);
        po.setZiNv(ziNv);
        po.setCaiBo(caiBo);
        po.setJie(jie);
        po.setQianYi(qianYi);
        po.setNuPu(nuPu);
        po.setShiYe(shiYe);
        po.setTianZhai(tianZhai);
        po.setFuDe(fuDe);
        po.setFuMu(fuMu);
        return po;
    }

    private static StartSmallLimitPo xiaoXian(String yearH, String gender, String zhiGong, String xiaoXian) {
        StartSmallLimitPo po = new StartSmallLimitPo();
        po.setId(nextId());
        po.setYearH(yearH);
        po.setGender(gender);
        po.setZhiGong(zhiGong);
        po.setXiaoXian(xiaoXian);
        return po;
    }
}
