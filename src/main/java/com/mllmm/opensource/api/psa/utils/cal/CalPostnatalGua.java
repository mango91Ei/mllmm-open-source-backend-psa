package com.mllmm.opensource.api.psa.utils.cal;

import static com.mllmm.opensource.api.psa.utils.PsaCons.NULL_STR;

/**
 * 根据先天卦计算后天卦
 *
 * @author mango
 * {@code @date} 2025/7/29 11:12
 */
public class CalPostnatalGua {

    /**
     * 水天需
     */
    public static String calGuaShuiTianXu(String hourE) {

        switch (hourE) {
            // 元堂在初九
            case "子":
            case "戌":
                return "风水涣 ䷺";

            // 元堂在九二
            case "亥":
            case "丑":
                return "火水未济 ䷿";

            //  元堂在九三
            case "寅":
                return "泽水困 ䷮";

            // 元堂在六四
            case "辰":
            case "午":
            case "申":
                return "天泽履 ䷉";

            // 元堂在六五
            case "卯":
                return "天地否 ䷋";

            // 元堂在上六
            case "巳":
            case "未":
            case "酉":
                return "天风姤 ䷫";
        }
        return NULL_STR;
    }

    /**
     * 水雷屯
     */
    public static String calGuaShuiLeiZhun(String hourE) {


        switch (hourE) {
            // 元堂在初九
            case "子":
            case "寅":
            case "戌":
                return "地水师 ䷆";

            // 元堂在六二
            case "辰":
            case "午":
                return "泽水困 ䷮";

            //  元堂在六三
            case "巳":
            case "未":
                return "火水未济 ䷿";

            // 元堂在六四
            case "申":
                return "雷泽归妹 ䷵";

            // 元堂在九五
            case "丑":
            case "卯":
            case "亥":
                return "雷地豫 ䷏";

            // 元堂在上六
            case "酉":
                return "雷风恒 ䷟";
        }
        return NULL_STR;
    }

    /**
     * 山水蒙
     */
    public static String calGuaShanShuiMeng(String hourE) {

        switch (hourE) {
            // 元堂在初六
            case "午":
            case "辰":
                return "泽山咸 ䷞";

            // 元堂在九二
            case "子":
            case "寅":
            case "戌":
                return "地山谦 ䷎";

            //  元堂在六三
            case "巳":
            case "未":
                return "风山渐 ䷴";

            // 元堂在六四
            case "申":
                return "水火既济 ䷾";

            // 元堂在九五
            case "酉":
                return "水风井 ䷯";

            // 元堂在上九
            case "丑":
            case "卯":
            case "亥":
                return "水地比 ䷇";
        }
        return NULL_STR;
    }

    /**
     * 天水讼
     */
    public static String calTianShuiSong(String hourE) {

        switch (hourE) {
            // 元堂在初六
            case "午":
            case "申":
            case "辰":
                return "泽天夬 ䷪";

            // 元堂在九二
            case "戌":
            case "子":
                return "地天泰 ䷊";

            // 元堂在六三
            case "未":
            case "酉":
            case "巳":
                return "风天小畜 ䷈";

            // 元堂在九四
            case "亥":
            case "丑":
                return "水风井 ䷯";

            // 元堂在九五
            case "寅":
                return "水火既济 ䷾";
            // 元堂在上九
            case "卯":
                return "水泽节 ䷻";

        }
        return NULL_STR;
    }

    /**
     * 地水师
     */
    public static String calDiShuiShi(String hourE) {


        switch (hourE) {
            // 元堂在初六
            case "午":
            case "寅":
                return "泽水困 ䷮";

            // 元堂在九二
            case "子":
            case "丑":
            case "亥":
                return "坤为地 ䷁";

            // 元堂在六三
            case "未":
            case "卯":
                return "风地观 ䷓";

            // 元堂在六四
            case "申":
            case "辰":
                return "水雷屯 ䷂";

            // 元堂在六五
            case "酉":
            case "巳":
                return "坎为水 ䷜";

            // 元堂在上六
            case "戌":
                return "水山蹇 ䷦";

        }
        return NULL_STR;
    }

    /**
     * 水地比
     */
    public static String calShuiDiBi(String hourE) {


        switch (hourE) {
            // 元堂在初六
            case "午":
            case "寅":
                return "雷水解 ䷧";
            // 元堂在六二
            case "未":
            case "卯":
                return "坎为水 ䷜";

            // 元堂在六三
            case "申":
            case "辰":
                return "山水蒙 ䷃";

            // 元堂在六四
            case "酉":
            case "巳":
                return "地泽临 ䷒";

            // 元堂在九五
            case "亥":
            case "子":
            case "丑":
                return "坤为地 ䷁";

            // 元堂在上六
            case "戌":
                return "地风升 ䷭";

        }
        return NULL_STR;
    }

    /**
     * 风天小畜
     */
    public static String calFengTianXiaoChu(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "申":
            case "子":
                return "巽为风 ䷸";

            // 元堂在九二
            case "酉":
            case "丑":
                return "火风鼎 ䷱";

            // 元堂在九三
            case "戌":
            case "寅":
                return "泽风大过 ䷛";

            // 元堂在六四
            case "巳":
            case "午":
            case "未":
                return "乾为天 ䷀";


            // 元堂在九五
            case "亥":
            case "卯":
                return "天山遁 ䷠";

            // 元堂在上九
            case "辰":
                return "天水讼 ䷅";

        }
        return NULL_STR;
    }

    /**
     * 天泽履
     */
    public static String calTianZeLv(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "申":
            case "子":
                return "水天需 ䷄";

            // 元堂在九二
            case "酉":
            case "丑":
                return "雷天大壮 ䷡";

            // 元堂在六三
            case "巳":
            case "午":
            case "未":
                return "乾为天 ䷀";

            // 元堂在九四
            case "戌":
            case "寅":
                return "泽风大过 ䷛";

            // 元堂在九五
            case "亥":
            case "卯":
                return "泽火革 ䷰";

            // 元堂在上九
            case "辰":
                return "兑为泽 ䷹";


        }
        return NULL_STR;
    }

    /**
     * 地天泰
     */
    public static String calDiTianTai(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "午":
            case "酉":
                return "雷天大壮 ䷡";

            // 元堂在六二
            case "未":
            case "戌":
                return "水天需 ䷄";

            // 元堂在六三
            case "申":
            case "亥":
                return "山天大畜 ䷙";

            // 元堂在九四
            case "子":
            case "卯":
                return "地风升 ䷭";

            // 元堂在九五
            case "丑":
            case "辰":
                return "地火明夷 ䷣";

            // 元堂在上九
            case "寅":
            case "巳":
                return "地泽临 ䷒";
        }
        return NULL_STR;
    }

    /**
     * 天地否
     */
    public static String calTianDiPi(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "卯":
                return "风地观 ䷓";

            // 元堂在九二
            case "丑":
            case "辰":
                return "火地晋 ䷢";

            // 元堂在九三
            case "寅":
            case "巳":
                return "泽地萃 ䷬";

            // 元堂在六四
            case "午":
            case "酉":
                return "天雷无妄 ䷘";

            // 元堂在六五
            case "未":
            case "戌":
                return "天水讼 ䷅";

            // 元堂在上六
            case "申":
            case "亥":
                return "天山遁 ䷠";
        }
        return NULL_STR;
    }

    /**
     * 天火同人
     */
    public static String calTianHuoTongRen(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "申":
                return "山天大畜 ䷙";

            // 元堂在六二
            case "巳":
            case "午":
            case "未":
                return "乾为天 ䷀";

            // 元堂在九三
            case "酉":
            case "丑":
                return "雷天大壮 ䷡";

            // 元堂在九四
            case "戌":
            case "寅":
                return "火风鼎 ䷱";

            // 元堂在九五
            case "卯":
            case "亥":
                return "离为火 ䷝";

            // 元堂在上九
            case "辰":
                return "火泽睽 ䷥";
        }
        return NULL_STR;
    }

    /**
     * 火天大有
     */
    public static String calHuoTianDaYou(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "申":
                return "风火家人 ䷤";

            // 元堂在九二
            case "丑":
            case "酉":
                return "离为火 ䷝";

            // 元堂在九三
            case "戌":
            case "寅":
                return "泽火革 ䷰";

            // 元堂在九四
            case "亥":
            case "卯":
                return "天山遁 ䷠";

            // 元堂在六五
            case "巳":
            case "午":
            case "未":
                return "乾为天 ䷀";

            // 元堂在上九
            case "辰":
                return "天雷无妄 ䷘";
        }
        return NULL_STR;
    }

    /**
     * 地山谦
     */
    public static String calDiShanQian(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "午":
            case "寅":
                return "火地晋 ䷢";

            // 元堂在六二
            case "未":
            case "卯":
                return "风地观 ䷓";

            // 元堂在九三
            case "亥":
            case "子":
            case "丑":
                return "坤为地 ䷁";

            // 元堂在六四
            case "申":
            case "辰":
                return "山雷颐 ䷚";

            // 元堂在六五
            case "巳":
            case "酉":
                return "山水蒙 ䷃";

            // 元堂在上九
            case "戌":
                return "艮为山 ䷳";
        }
        return NULL_STR;
    }

    /**
     * 雷地豫
     */
    public static String calLeiDiYu(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "午":
            case "寅":
                return "震为雷 ䷲";

            // 元堂在六二
            case "未":
            case "卯":
                return "水雷屯 ䷂";

            // 元堂在六三
            case "申":
            case "辰":
                return "山雷颐 ䷚";

            // 元堂在九四
            case "亥":
            case "子":
            case "丑":
                return "坤为地 ䷁";

            // 元堂在六五
            case "巳":
            case "酉":
                return "雷泽归妹 ䷵";

            // 元堂在上九
            case "戌":
                return "地火明夷 ䷣";
        }
        return NULL_STR;
    }

    /**
     * 泽雷随
     */
    public static String calZeLeiSui(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "卯":
                return "地泽临 ䷒";

            // 元堂在六二
            case "午":
            case "酉":
                return "兑为泽 ䷹";

            // 元堂在六三
            case "未":
            case "戌":
                return "火泽睽 ䷥";

            // 元堂在九四
            case "辰":
            case "丑":
                return "雷水解 ䷧";

            // 元堂在九五
            case "巳":
            case "寅":
                return "震为雷 ䷲";

            // 元堂在上六
            case "申":
            case "亥":
                return "雷天大壮 ䷡";
        }
        return NULL_STR;
    }

    /**
     * 山风蛊
     */
    public static String calShanFengGu(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "午":
            case "酉":
                return "天山遁 ䷠";

            // 元堂在九二
            case "子":
            case "卯":
                return "艮为山 ䷳";

            // 元堂在九三
            case "辰":
            case "丑":
                return "水山蹇 ䷦";

            // 元堂在六四
            case "未":
            case "戌":
                return "风火家人 ䷤";

            // 元堂在六五
            case "申":
            case "亥":
                return "巽为风 ䷸";

            // 元堂在上九
            case "寅":
            case "巳":
                return "风地观 ䷓";
        }
        return NULL_STR;
    }

    /**
     * 地泽临
     */
    public static String calDiZeLin(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "寅":
            case "戌":
                return "水地比 ䷇";

            // 元堂在九二
            case "丑":
            case "卯":
            case "亥":
                return "雷地豫 ䷏";

            // 元堂在九三
            case "辰":
            case "午":
                return "天地否 ䷋";

            // 元堂在六四
            case "未":
            case "巳":
                return "泽雷随 ䷐";

            // 元堂在六五
            case "申":
                return "泽水困 ䷮";

            // 元堂在上六
            case "酉":
                return "泽山咸 ䷞";
        }
        return NULL_STR;
    }

    /**
     * 风地观
     */
    public static String calFengDiGuan(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "午":
            case "辰":
                return "雷风恒 ䷟";

            // 元堂在六二
            case "未":
            case "巳":
                return "水风井 ䷯";

            // 元堂在六三
            case "申":
                return "山风蛊 ䷑";

            // 元堂在六四
            case "酉":
                return "地天泰 ䷊";

            // 元堂在九五
            case "戌":
            case "子":
            case "寅":
                return "地山谦 ䷎";

            // 元堂在上六
            case "卯":
            case "丑":
            case "亥":
                return "地水师 ䷆";
        }
        return NULL_STR;
    }

    /**
     * 火雷噬嗑
     */
    public static String calHuoLeiShiKe(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "卯":
                return "地火明夷 ䷣";

            // 元堂在六二
            case "午":
            case "酉":
                return "泽火革 ䷰";

            // 元堂在六三
            case "未":
            case "戌":
                return "离为火 ䷝";

            // 元堂在九四
            case "辰":
            case "丑":
                return "雷山小过 ䷽";

            // 元堂在九五
            case "申":
            case "亥":
                return "雷天大壮 ䷡";

            // 元堂在上六
            case "寅":
            case "巳":
                return "震为雷 ䷲";
        }
        return NULL_STR;
    }

    /**
     * 山火贲
     */
    public static String calShanHuoBen(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "卯":
                return "艮为山 ䷳";

            // 元堂在六二
            case "午":
            case "酉":
                return "天山遁 ䷠";

            // 元堂在九三
            case "丑":
            case "辰":
                return "雷山小过 ䷽";

            // 元堂在六四
            case "未":
            case "戌":
                return "离为火 ䷝";

            // 元堂在六五
            case "申":
            case "亥":
                return "火风鼎 ䷱";

            // 元堂在上九
            case "寅":
            case "巳":
                return "火地晋 ䷢";
        }
        return NULL_STR;
    }

    /**
     * 山地剥
     */
    public static String calShanDiBo(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "午":
            case "寅":
                return "雷山小过 ䷽";

            // 元堂在六二
            case "未":
            case "卯":
                return "水山蹇 ䷦";

            // 元堂在六三
            case "申":
            case "辰":
                return "艮为山 ䷳";

            // 元堂在六四
            case "酉":
            case "巳":
                return "地火明夷 ䷣";

            // 元堂在六五
            case "戌":
                return "地风升 ䷭";

            // 元堂在上九
            case "子":
            case "丑":
            case "亥":
                return "坤为地 ䷁";
        }
        return NULL_STR;
    }

    /**
     * 地雷复
     */
    public static String calDiLeiFu(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "丑":
            case "亥":
                return "坤为地 ䷁";

            // 元堂在六二
            case "午":
            case "寅":
                return "泽地萃 ䷬";

            // 元堂在六三
            case "未":
            case "卯":
                return "火地晋 ䷢";

            // 元堂在六四
            case "申":
            case "辰":
                return "震为雷 ䷲";

            // 元堂在六五
            case "酉":
            case "巳":
                return "雷水解 ䷧";

            // 元堂在上六
            case "戌":
                return "雷山小过 ䷽";
        }
        return NULL_STR;
    }

    /**
     * 天雷无妄
     */
    public static String calTianLeiWuWang(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "戌":
                return "地天泰 ䷊";

            // 元堂在六二
            case "午":
            case "申":
            case "辰":
                return "泽天夬 ䷪";

            // 元堂在六三
            case "巳":
            case "未":
            case "酉":
                return "火地晋 ䷢";

            // 元堂在九四
            case "亥":
            case "丑":
                return "雷风恒 ䷟";

            // 元堂在九五
            case "寅":
                return "雷火丰 ䷶";

            // 元堂在上九
            case "卯":
                return "雷泽归妹 ䷵";
        }
        return NULL_STR;
    }

    /**
     * 山天大畜
     */
    public static String calShanTianDaChu(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "戌":
                return "风山渐 ䷴";

            // 元堂在九二
            case "亥":
            case "丑":
                return "火山旅 ䷷";

            // 元堂在九三
            case "寅":
                return "泽山咸 ䷞";

            // 元堂在六四
            case "辰":
            case "午":
            case "申":
                return "天火同人 ䷌";

            // 元堂在六五
            case "巳":
            case "未":
            case "酉":
                return "天风姤 ䷫";

            // 元堂在上九
            case "卯":
                return "天地否 ䷋";
        }
        return NULL_STR;
    }

    /**
     * 山雷颐
     */
    public static String calShanLeiYi(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "寅":
            case "戌":
                return "地山谦 ䷎";

            // 元堂在六二
            case "午":
            case "辰":
                return "泽山咸 ䷞";

            // 元堂在六三
            case "巳":
            case "未":
                return "火山旅 ䷷";

            // 元堂在六四
            case "申":
                return "雷火丰 ䷶";

            // 元堂在六五
            case "酉":
                return "雷风恒 ䷟";

            // 元堂在上九
            case "卯":
            case "丑":
            case "亥":
                return "雷地豫 ䷏";
        }
        return NULL_STR;
    }

    /**
     * 泽风大过
     */
    public static String calZeFengDaGuo(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "辰":
            case "午":
            case "申":
                return "天泽履 ䷉";

            // 元堂在九二
            case "子":
            case "戌":
                return "山泽损 ䷨";

            // 元堂在九三
            case "丑":
            case "亥":
                return "水泽节 ䷻";

            // 元堂在九四
            case "寅":
                return "风水涣 ䷺";

            // 元堂在九五
            case "卯":
                return "风雷益 ䷩";

            // 元堂在上六
            case "巳":
            case "未":
            case "酉":
                return "风天小畜 ䷈";
        }
        return NULL_STR;
    }

    /**
     * 坎为水
     */
    public static String calKanWeiShui(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "辰":
            case "午":
                return "泽水困 ䷮";

            // 元堂在九二
            case "子":
            case "戌":
            case "寅":
                return "地水师 ䷆";

            // 元堂在六三
            case "未":
            case "巳":
                return "风水涣 ䷺";

            // 元堂在六四
            case "申":
                return "水泽节 ䷻";

            // 元堂在九五
            case "卯":
            case "亥":
            case "丑":
                return "水雷屯 ䷂";

            // 元堂在上六
            case "酉":
                return "水风井 ䷯";
        }
        return NULL_STR;
    }

    /**
     * 离为火
     */
    public static String calLiWeiHuo(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "戌":
                return "山火贲 ䷕";

            // 元堂在六二
            case "辰":
            case "午":
            case "申":
                return "天火同人 ䷌";

            // 元堂在九三
            case "亥":
            case "丑":
                return "雷火丰 ䷶";

            // 元堂在九四
            case "寅":
                return "火山旅 ䷷";

            // 元堂在九五
            case "巳":
            case "未":
            case "酉":
                return "火天大有 ䷍";

            // 元堂在上六
            case "卯":
                return "火雷噬嗑 ䷔";
        }
        return NULL_STR;
    }

    /**
     * 泽山咸
     */
    public static String calZeShanXian(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "午":
            case "酉":
                return "火泽睽 ䷥";

            // 元堂在六二
            case "未":
            case "戌":
                return "风泽中孚 ䷼";

            // 元堂在九三
            case "子":
            case "卯":
                return "地泽临 ䷒";

            // 元堂在九四
            case "丑":
            case "辰":
                return "山水蒙 ䷃";

            // 元堂在九五
            case "巳":
            case "寅":
                return "山雷颐 ䷚";

            // 元堂在上六
            case "申":
            case "亥":
                return "山天大畜 ䷙";
        }
        return NULL_STR;
    }

    /**
     * 雷风恒
     */
    public static String calLeiFengHeng(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "午":
            case "酉":
                return "天雷无妄 ䷘";

            // 元堂在九二
            case "子":
            case "卯":
                return "山雷颐 ䷚";

            // 元堂在九三
            case "丑":
            case "辰":
                return "水雷屯 ䷂";

            // 元堂在九四
            case "寅":
            case "巳":
                return "风地观 ䷓";

            // 元堂在九五
            case "未":
            case "戌":
                return "风泽中孚 ䷼";

            // 元堂在上六
            case "申":
            case "亥":
                return "风火家人 ䷤";
        }
        return NULL_STR;
    }

    /**
     * 天山遁
     */
    public static String calTianShanDun(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "午":
            case "申":
            case "辰":
                return "火天大有 ䷍";

            // 元堂在六二
            case "未":
            case "酉":
            case "巳":
                return "风天小畜 ䷈";

            // 元堂在九三
            case "戌":
            case "子":
                return "地天泰 ䷊";

            // 元堂在九四
            case "亥":
            case "丑":
                return "山风蛊 ䷑";

            // 元堂在九五
            case "寅":
                return "山火贲 ䷕";

            // 元堂在上六
            case "卯":
                return "山泽损 ䷨";
        }
        return NULL_STR;
    }

    /**
     * 雷天大壮
     */
    public static String calLeiTianDaZhuang(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "戌":
                return "风雷益 ䷩";

            // 元堂在九二
            case "亥":
            case "丑":
                return "风天小畜 ䷈";

            // 元堂在九三
            case "寅":
                return "火雷噬嗑 ䷔";

            // 元堂在九四
            case "卯":
                return "天地否 ䷋";

            // 元堂在六五
            case "辰":
            case "午":
            case "申":
                return "天泽履 ䷉";

            // 元堂在上六
            case "巳":
            case "未":
            case "酉":
                return "天火同人 ䷌";
        }
        return NULL_STR;
    }

    /**
     * 火地晋
     */
    public static String calHuoDiJin(String hourE) {


        switch (hourE) {

            // 元堂在初六
            case "辰":
            case "午":
                return "雷火丰 ䷶";

            // 元堂在六二
            case "巳":
            case "未":
                return "水火既济 ䷾";

            // 元堂在六三
            case "申":
                return "山火贲 ䷕";

            // 元堂在九四
            case "子":
            case "寅":
            case "戌":
                return "地山谦 ䷎";

            // 元堂在六五
            case "酉":
                return "地天泰 ䷊";

            // 元堂在上六
            case "亥":
            case "丑":
            case "卯":
                return "地雷复 ䷗";
        }
        return NULL_STR;
    }

    /**
     * 地火明夷
     */
    public static String calDiHuoMingYi(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "寅":
            case "戌":
                return "山地剥 ䷖";

            // 元堂在六二
            case "辰":
            case "午":
                return "天地否 ䷋";

            // 元堂在六三
            case "亥":
            case "丑":
            case "卯":
                return "雷地豫 ䷏";

            // 元堂在六四
            case "巳":
            case "未":
                return "火雷噬嗑 ䷔";

            // 元堂在六五
            case "申":
                return "火水未济 ䷿";

            // 元堂在上六
            case "酉":
                return "火山旅 ䷷";
        }
        return NULL_STR;
    }

    /**
     * 风火家人
     */
    public static String calFengHuoJiaRen(String hourE) {


        switch (hourE) {

            // 元堂在初九
            case "子":
            case "戌":
                return "山风蛊 ䷑";

            // 元堂在六二
            case "辰":
            case "午":
            case "申":
                return "天风姤 ䷫";

            // 元堂在九三
            case "亥":
            case "丑":
                return "雷风恒 ䷟";

            // 元堂在六四
            case "巳":
            case "未":
            case "酉":
                return "火天大有 ䷍";

            // 元堂在九五
            case "寅":
                return "火山旅 ䷷";

            // 元堂在上六
            case "卯":
                return "火水未济 ䷿";
        }
        return NULL_STR;
    }

    /**
     * 火泽睽
     */
    public static String calHuoZeKui(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "戌":
                return "水火既济 ䷾";

            // 元堂在九二
            case "丑":
            case "亥":
                return "雷火丰 ䷶";

            // 元堂在六三
            case "辰":
            case "午":
            case "申":
                return "天火同人 ䷌";

            // 元堂在九四
            case "寅":
                return "泽山咸 ䷞";

            // 元堂在六五
            case "未":
            case "酉":
            case "巳":
                return "泽天夬 ䷪";

            // 元堂在上九
            case "卯":
                return "泽雷随 ䷐";
        }
        return NULL_STR;
    }

    /**
     * 水山蹇
     */
    public static String calShuiShanJian(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "辰":
            case "午":
                return "火水未济 ䷿";

            // 元堂在六二
            case "未":
            case "巳":
                return "风水涣 ䷺";

            // 元堂在九三
            case "子":
            case "寅":
            case "戌":
                return "地水师 ䷆";

            // 元堂在六四
            case "申":
                return "山泽损 ䷨";

            // 元堂在九五
            case "亥":
            case "丑":
            case "卯":
                return "山地剥 ䷖";

            // 元堂在上六
            case "酉":
                return "山风蛊 ䷑";
        }
        return NULL_STR;
    }

    /**
     * 雷水解
     */
    public static String calLeiShuiJie(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "辰":
            case "午":
                return "泽雷随 ䷐";

            // 元堂在九二
            case "子":
            case "寅":
            case "戌":
                return "地雷复 ䷗";

            // 元堂在六三
            case "巳":
            case "未":
                return "风雷益 ䷩";

            // 元堂在九四
            case "丑":
            case "卯":
            case "亥":
                return "水地比 ䷇";

            // 元堂在六五
            case "申":
                return "水泽节 ䷻";

            // 元堂在上六
            case "酉":
                return "水火既济 ䷾";
        }
        return NULL_STR;
    }

    /**
     * 山泽损
     */
    public static String calShanZeSun(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "卯":
                return "水山蹇 ䷦";

            // 元堂在九二
            case "丑":
            case "辰":
                return "雷山小过 ䷽";

            // 元堂在六三
            case "午":
            case "酉":
                return "天山遁 ䷠";

            // 元堂在六四
            case "未":
            case "戌":
                return "泽火革 ䷰";

            // 元堂在六五
            case "申":
            case "亥":
                return "泽风大过 ䷛";

            // 元堂在上九
            case "寅":
            case "巳":
                return "泽地萃 ䷬";
        }
        return NULL_STR;
    }

    /**
     * 风雷益
     */
    public static String calFengLeiYi(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "卯":
                return "地风升 ䷭";

            // 元堂在六二
            case "午":
            case "酉":
                return "泽风大过 ䷛";

            // 元堂在六三
            case "未":
            case "戌":
                return "火风鼎 ䷱";

            // 元堂在六四
            case "申":
            case "亥":
                return "雷天大壮 ䷡";

            // 元堂在九五
            case "丑":
            case "辰":
                return "雷山小过 ䷽";

            // 元堂在上九
            case "寅":
            case "巳":
                return "雷水解 ䷧";
        }
        return NULL_STR;
    }

    /**
     * 泽天夬
     */
    public static String calZeTianGuai(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "申":
                return "风泽中孚 ䷼";

            // 元堂在九二
            case "丑":
            case "酉":
                return "火泽睽 ䷥";

            // 元堂在九三
            case "寅":
            case "戌":
                return "兑为泽 ䷹";

            // 元堂在九四
            case "卯":
            case "亥":
                return "天水讼 ䷅";

            // 元堂在九五
            case "辰":
                return "天雷无妄 ䷘";

            // 元堂在上六
            case "午":
            case "巳":
            case "未":
                return "乾为天 ䷀";
        }
        return NULL_STR;
    }

    /**
     * 天风姤
     */
    public static String calTianFengGou(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "巳":
            case "午":
            case "未":
                return "乾为天 ䷀";

            // 元堂在九二
            case "子":
            case "申":
                return "山天大畜 ䷙";

            // 元堂在九三
            case "丑":
            case "酉":
                return "水天需 ䷄";

            // 元堂在九四
            case "寅":
            case "戌":
                return "巽为风 ䷸";

            // 元堂在九五
            case "亥":
            case "卯":
                return "风火家人 ䷤";

            // 元堂在上九
            case "辰":
                return "风泽中孚 ䷼";
        }
        return NULL_STR;
    }

    /**
     * 泽地萃
     */
    public static String calZeDiCui(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "午":
            case "辰":
                return "雷泽归妹 ䷵";

            // 元堂在六二
            case "未":
            case "巳":
                return "水泽节 ䷻";

            // 元堂在六三
            case "申":
                return "山泽损 ䷨";

            // 元堂在九四
            case "寅":
            case "子":
            case "戌":
                return "地水师 ䷆";

            // 元堂在九五
            case "亥":
            case "卯":
            case "丑":
                return "地雷复 ䷗";

            // 元堂在上六
            case "酉":
                return "地天泰 ䷊";
        }
        return NULL_STR;
    }

    /**
     * 地风升
     */
    public static String calDiFengSheng(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "午":
            case "辰":
                return "天地否 ䷋";

            // 元堂在九二
            case "寅":
            case "子":
            case "戌":
                return "山地剥 ䷖";

            // 元堂在九三
            case "亥":
            case "卯":
            case "丑":
                return "水地比 ䷇";

            // 元堂在六四
            case "巳":
            case "未":
                return "风雷益 ䷩";

            // 元堂在六五
            case "申":
                return "风水涣 ䷺";

            // 元堂在上六
            case "酉":
                return "风山渐 ䷴";
        }
        return NULL_STR;
    }

    /**
     * 泽水困
     */
    public static String calZeShuiKun(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "午":
            case "酉":
                return "兑为泽 ䷹";

            // 元堂在九二
            case "子":
            case "卯":
                return "地泽临 ䷒";

            // 元堂在六三
            case "未":
            case "戌":
                return "风泽中孚 ䷼";

            // 元堂在九四
            case "丑":
            case "辰":
                return "坎为水 ䷜";

            // 元堂在九五
            case "寅":
            case "巳":
                return "水雷屯 ䷂";

            // 元堂在上六
            case "申":
            case "亥":
                return "水天需 ䷄";
        }
        return NULL_STR;
    }

    /**
     * 水风井
     */
    public static String calShuiFengJing(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "午":
            case "酉":
                return "天水讼 ䷅";

            // 元堂在九二
            case "子":
            case "卯":
                return "山水蒙 ䷃";

            // 元堂在九三
            case "丑":
            case "辰":
                return "坎为水 ䷜";

            // 元堂在六四
            case "未":
            case "戌":
                return "风泽中孚 ䷼";

            // 元堂在九五
            case "寅":
            case "巳":
                return "风地观 ䷓";

            // 元堂在上六
            case "申":
            case "亥":
                return "巽为风 ䷸";
        }
        return NULL_STR;
    }

    /**
     * 泽火革
     */
    public static String calZeHuoGe(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "戌":
                return "山泽损 ䷨";

            // 元堂在六二
            case "辰":
            case "午":
            case "申":
                return "天泽履 ䷉";

            // 元堂在九三
            case "丑":
            case "亥":
                return "雷泽归妹 ䷵";

            // 元堂在九四
            case "寅":
                return "火水未济 ䷿";

            // 元堂在九五
            case "卯":
                return "火雷噬嗑 ䷔";

            // 元堂在上六
            case "巳":
            case "未":
            case "酉":
                return "火天大有 ䷍";
        }
        return NULL_STR;
    }

    /**
     * 火风鼎
     */
    public static String calHuoFengDing(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "辰":
            case "午":
            case "申":
                return "天火同人 ䷌";

            // 元堂在九二
            case "子":
            case "戌":
                return "山火贲 ䷕";

            // 元堂在九三
            case "丑":
            case "亥":
                return "水火既济 ䷾";

            // 元堂在九四
            case "寅":
                return "风山渐 ䷴";

            // 元堂在六五
            case "巳":
            case "未":
            case "酉":
                return "风天小畜 ䷈";

            // 元堂在上九
            case "卯":
                return "风雷益 ䷩";
        }
        return NULL_STR;
    }

    /**
     * 震为雷
     */
    public static String calZhenWeiLei(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "寅":
            case "戌":
                return "地雷复 ䷗";

            // 元堂在六二
            case "辰":
            case "午":
                return "泽雷随 ䷐";

            // 元堂在六三
            case "巳":
            case "未":
                return "火雷噬嗑 ䷔";

            // 元堂在九四
            case "丑":
            case "卯":
            case "亥":
                return "雷地豫 ䷏";

            // 元堂在六五
            case "申":
                return "雷泽归妹 ䷵";

            // 元堂在上六
            case "酉":
                return "雷火丰 ䷶";
        }
        return NULL_STR;
    }

    /**
     * 艮为山
     */
    public static String calGenWeiShan(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "辰":
            case "午":
                return "火山旅 ䷷";

            // 元堂在六二
            case "巳":
            case "未":
                return "风山渐 ䷴";

            // 元堂在九三
            case "子":
            case "寅":
            case "戌":
                return "地山谦 ䷎";

            // 元堂在六四
            case "申":
                return "山火贲 ䷕";

            // 元堂在六五
            case "酉":
                return "山风蛊 ䷑";

            // 元堂在上六
            case "亥":
            case "卯":
            case "丑":
                return "山地剥 ䷖";
        }
        return NULL_STR;
    }

    /**
     * 风山渐
     */
    public static String calShanFengJian(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "酉":
            case "午":
                return "火山旅 ䷷";

            // 元堂在六二
            case "戌":
            case "未":
                return "风山渐 ䷴";

            // 元堂在九三
            case "子":
            case "卯":
                return "地山谦 ䷎";

            // 元堂在六四
            case "申":
            case "亥":
                return "山天大畜 ䷙";

            // 元堂在九五
            case "丑":
            case "辰":
                return "艮为山 ䷳";

            // 元堂在上九
            case "寅":
            case "巳":
                return "山水蒙 ䷃";
        }
        return NULL_STR;
    }

    /**
     * 雷泽归妹
     */
    public static String calLeiZeGuiMei(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "卯":
                return "水雷屯 ䷂";

            // 元堂在九二
            case "丑":
            case "辰":
                return "震为雷 ䷲";

            // 元堂在六三
            case "午":
            case "酉":
                return "天雷无妄 ䷘";

            // 元堂在九四
            case "寅":
            case "巳":
                return "泽地萃 ䷬";

            // 元堂在六五
            case "未":
            case "戌":
                return "兑为泽 ䷹";

            // 元堂在上六
            case "申":
            case "亥":
                return "泽火革 ䷰";
        }
        return NULL_STR;
    }

    /**
     * 雷火丰
     */
    public static String calLeiHuoFeng(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "卯":
                return "山雷颐 ䷚";

            // 元堂在六二
            case "午":
            case "酉":
                return "天雷无妄 ䷘";

            // 元堂在九三
            case "丑":
            case "辰":
                return "震为雷 ䷲";

            // 元堂在九四
            case "寅":
            case "巳":
                return "火地晋 ䷢";

            // 元堂在六五
            case "未":
            case "戌":
                return "火泽睽 ䷥";

            // 元堂在上六
            case "申":
            case "亥":
                return "离为火 ䷝";
        }
        return NULL_STR;
    }

    /**
     * 火山旅
     */
    public static String calHuoShanLv(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "午":
            case "酉":
                return "离为火 ䷝";

            // 元堂在六二
            case "未":
            case "戌":
                return "风火家人 ䷤";

            // 元堂在九三
            case "子":
            case "卯":
                return "地火明夷 ䷣";

            // 元堂在九四
            case "丑":
            case "辰":
                return "艮为山 ䷳";

            // 元堂在六五
            case "申":
            case "亥":
                return "山天大畜 ䷙";

            // 元堂在上九
            case "寅":
            case "巳":
                return "山雷颐 ䷚";
        }
        return NULL_STR;
    }

    /**
     * 巽为风
     */
    public static String calXunWeiFeng(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "午":
            case "辰":
            case "申":
                return "天风姤 ䷫";

            // 元堂在九二
            case "子":
            case "戌":
                return "山风蛊 ䷑";

            // 元堂在九三
            case "丑":
            case "亥":
                return "水风井 ䷯";

            // 元堂在六四
            case "巳":
            case "未":
            case "酉":
                return "风天小畜 ䷈";

            // 元堂在九五
            case "寅":
                return "风山渐 ䷴";

            // 元堂在上九
            case "卯":
                return "风水涣 ䷺";
        }
        return NULL_STR;
    }

    /**
     * 兑为泽
     */
    public static String calDuiWeiZe(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "戌":
                return "水泽节 ䷻";

            // 元堂在九二
            case "丑":
            case "亥":
                return "雷泽归妹 ䷵";

            // 元堂在六三
            case "辰":
            case "午":
            case "申":
                return "天泽履 ䷉";

            // 元堂在九四
            case "寅":
                return "泽水困 ䷮";

            // 元堂在九五
            case "卯":
                return "泽雷随 ䷐";

            // 元堂在上六
            case "巳":
            case "未":
            case "酉":
                return "泽天夬 ䷪";
        }
        return NULL_STR;
    }

    /**
     * 风水涣
     */
    public static String calFengShuiHuan(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "午":
            case "酉":
                return "泽风大过 ䷛";

            // 元堂在九二
            case "子":
            case "卯":
                return "地风升 ䷭";

            // 元堂在六三
            case "未":
            case "戌":
                return "巽为风 ䷸";

            // 元堂在六四
            case "申":
            case "亥":
                return "水天需 ䷄";

            // 元堂在九五
            case "丑":
            case "辰":
                return "水山蹇 ䷦";

            // 元堂在上九
            case "巳":
            case "寅":
                return "坎为水 ䷜";
        }
        return NULL_STR;
    }

    /**
     * 水泽节
     */
    public static String calShuiZeJie(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "卯":
                return "坎为水 ䷜";

            // 元堂在九二
            case "丑":
            case "辰":
                return "雷水解 ䷧";

            // 元堂在六三
            case "午":
            case "酉":
                return "天水讼 ䷅";

            // 元堂在六四
            case "未":
            case "戌":
                return "兑为泽 ䷹";

            // 元堂在九五
            case "寅":
            case "巳":
                return "泽地萃 ䷬";

            // 元堂在上六
            case "申":
            case "亥":
                return "泽风大过 ䷛";
        }
        return NULL_STR;
    }

    /**
     * 风泽中孚
     */
    public static String calFengZeZhongFu(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "戌":
                return "水风井 ䷯";

            // 元堂在九二
            case "丑":
            case "亥":
                return "雷风恒 ䷟";

            // 元堂在六三
            case "午":
            case "辰":
            case "申":
                return "天风姤 ䷫";

            // 元堂在六四
            case "未":
            case "巳":
            case "酉":
                return "泽天夬 ䷪";

            // 元堂在九五
            case "寅":
                return "泽山咸 ䷞";

            // 元堂在上九
            case "卯":
                return "泽水困 ䷮";
        }
        return NULL_STR;
    }

    /**
     * 雷山小过
     */
    public static String calLeiShanXiaoGuo(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "辰":
            case "午":
                return "火雷噬嗑 ䷔";

            // 元堂在六二
            case "巳":
            case "未":
                return "风雷益 ䷩";

            // 元堂在九三
            case "子":
            case "寅":
            case "戌":
                return "地雷复 ䷗";

            // 元堂在九四
            case "亥":
            case "卯":
            case "丑":
                return "山地剥 ䷖";

            // 元堂在六五
            case "申":
                return "山泽损 ䷨";

            // 元堂在上六
            case "酉":
                return "山火贲 ䷕";
        }
        return NULL_STR;
    }

    /**
     * 水火既济
     */
    public static String calShuiHuoJiJi(String hourE) {

        switch (hourE) {

            // 元堂在初九
            case "子":
            case "卯":
                return "山水蒙 ䷃";

            // 元堂在六二
            case "午":
            case "酉":
                return "天水讼 ䷅";

            // 元堂在九三
            case "丑":
            case "辰":
                return "雷水解 ䷧";

            // 元堂在六四
            case "未":
            case "戌":
                return "火泽睽 ䷥";

            // 元堂在九五
            case "寅":
            case "巳":
                return "火地晋 ䷢";

            // 元堂在上六
            case "申":
            case "亥":
                return "火风鼎 ䷱";
        }
        return NULL_STR;
    }

    /**
     * 火水未济
     */
    public static String calHuoShuiWeiJi(String hourE) {

        switch (hourE) {

            // 元堂在初六
            case "午":
            case "酉":
                return "泽火革 ䷰";

            // 元堂在九二
            case "子":
            case "卯":
                return "地火明夷 ䷣";

            // 元堂在六三
            case "未":
            case "戌":
                return "风火家人 ䷤";

            // 元堂在九四
            case "丑":
            case "辰":
                return "水山蹇 ䷦";

            // 元堂在六五
            case "申":
            case "亥":
                return "水天需 ䷄";

            // 元堂在上九
            case "寅":
            case "巳":
                return "水雷屯 ䷂";
        }
        return NULL_STR;
    }

    /**
     * 乾为天
     *
     * @param flag 1 冬至后夏至前 2 夏至后冬至前
     */
    public static String calQianWeiTian(String hourE, String gender, String flag) {


        if (gender.equals("男")) {
            switch (hourE) {

                // 元堂在初九
                case "子":
                case "卯":
                    return "风天小畜 ䷈";

                // 元堂在九二
                case "辰":
                case "丑":
                    return "火天大有 ䷍";

                // 元堂在九三
                case "巳":
                case "寅":
                    return "泽天夬 ䷪";

                // 元堂在九四
                case "午":
                case "酉":
                    return "天风姤 ䷫";

                // 元堂在九五
                case "戌":
                case "未":
                    return "天火同人 ䷌";

                // 元堂在上九
                case "申":
                case "亥":
                    return "天泽履 ䷉";
            }

        } else {

            // 女 -- 冬至后夏至前
            if (flag.equals("1")) {
                switch (hourE) {

                    // 元堂在初九
                    case "申":
                    case "亥":
                        return "风天小畜 ䷈";

                    // 元堂在九二
                    case "未":
                    case "戌":
                        return "火天大有 ䷍";

                    // 元堂在九三
                    case "午":
                    case "酉":
                        return "泽天夬 ䷪";

                    // 元堂在九四
                    case "巳":
                    case "寅":
                        return "天风姤 ䷫";

                    // 元堂在九五
                    case "辰":
                    case "丑":
                        return "天火同人 ䷌";

                    // 元堂在上九
                    case "子":
                    case "卯":
                        return "天泽履 ䷉";
                }
                // 女 -- 夏至后冬至前
            } else {

                switch (hourE) {

                    // 元堂在初九
                    case "子":
                    case "卯":
                        return "风天小畜 ䷈";

                    // 元堂在九二
                    case "丑":
                    case "辰":
                        return "火天大有 ䷍";

                    // 元堂在九三
                    case "巳":
                    case "寅":
                        return "泽天夬 ䷪";

                    // 元堂在九四
                    case "午":
                    case "酉":
                        return "天风姤 ䷫";

                    // 元堂在九五
                    case "未":
                    case "戌":
                        return "天火同人 ䷌";

                    // 元堂在上九
                    case "申":
                    case "亥":
                        return "天泽履 ䷉";
                }

            }

        }

        return NULL_STR;
    }

    /**
     * 坤为地
     *
     * @param flag 1 冬至后夏至前 2 夏至后冬至前
     */
    public static String calKunWeiDi(String hourE, String gender, String flag) {


        if (gender.equals("女")) {
            switch (hourE) {

                // 元堂在初六
                case "子":
                case "卯":
                    return "雷地豫 ䷏";

                // 元堂在六二
                case "辰":
                case "丑":
                    return "水地比 ䷇";

                // 元堂在六三
                case "巳":
                case "寅":
                    return "山地剥 ䷖";

                // 元堂在六四
                case "午":
                case "酉":
                    return "地雷复 ䷗";

                // 元堂在六五
                case "戌":
                case "未":
                    return "地水师 ䷆";

                // 元堂在上六
                case "申":
                case "亥":
                    return "地山谦 ䷎";
            }

        } else {

            // 男 -- 冬至后夏至前
            if (flag.equals("1")) {
                switch (hourE) {

                    // 元堂在初六
                    case "子":
                    case "卯":
                        return "雷地豫 ䷏";

                    // 元堂在六二
                    case "丑":
                    case "辰":
                        return "水地比 ䷇";

                    // 元堂在六三
                    case "巳":
                    case "寅":
                        return "山地剥 ䷖";

                    // 元堂在六四
                    case "午":
                    case "酉":
                        return "地雷复 ䷗";

                    // 元堂在六五
                    case "未":
                    case "戌":
                        return "地水师 ䷆";

                    // 元堂在上六
                    case "亥":
                    case "申":
                        return "地山谦 ䷎";
                }
                // 男 -- 夏至后冬至前
            } else {

                switch (hourE) {

                    // 元堂在初六
                    case "亥":
                    case "申":
                        return "雷地豫 ䷏";

                    // 元堂在六二
                    case "未":
                    case "戌":
                        return "水地比 ䷇";

                    // 元堂在六三
                    case "午":
                    case "酉":
                        return "山地剥 ䷖";

                    // 元堂在六四
                    case "寅":
                    case "巳":
                        return "地雷复 ䷗";

                    // 元堂在六五
                    case "丑":
                    case "辰":
                        return "地水师 ䷆";

                    // 元堂在上六
                    case "子":
                    case "卯":
                        return "地山谦 ䷎";
                }

            }

        }

        return NULL_STR;
    }
}
