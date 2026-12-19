package com.mllmm.opensource.api.psa.utils;

import com.mllmm.opensource.api.psa.model.vo.response.GongRes;
import com.mllmm.opensource.api.psa.model.vo.response.PsaModelInputVo;
import com.mllmm.opensource.api.psa.model.vo.response.PsaPalace12ResVo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 模型入参的确定性投影
 *
 * @author mango
 */
public final class PsaModelProjectionUtil {

    private PsaModelProjectionUtil() {
    }

    private static final String[] ZHI_ORDER = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};
    /**
     * 时辰 ← 小时（h=1,2→丑 … h=21,22→亥；h≥23 或 h<1 → 子）
     */
    private static final String ZHI_BY_HOUR = "丑寅卯辰巳午未申酉戌亥";

    /**
     * 十四正曜：主星提取与空宫判定的唯一依据（与 Python MAIN_STARS 一致）
     */
    private static final List<String> MAIN_STARS = Arrays.asList(
            "紫微", "天机", "太阳", "武曲", "天同", "廉贞", "天府",
            "太阴", "贪狼", "巨门", "天相", "天梁", "七杀", "破军");

    /**
     * 时辰 → [经络, 脏腑, 五行, 阴阳]（与 Python LIUZHU 一致）
     */
    private static final Map<String, String[]> LIUZHU = new LinkedHashMap<>();

    static {
        LIUZHU.put("子", new String[]{"胆经", "胆", "木", "阳"});
        LIUZHU.put("丑", new String[]{"肝经", "肝", "木", "阴"});
        LIUZHU.put("寅", new String[]{"肺经", "肺", "金", "阴"});
        LIUZHU.put("卯", new String[]{"大肠经", "大肠", "金", "阳"});
        LIUZHU.put("辰", new String[]{"胃经", "胃", "土", "阳"});
        LIUZHU.put("巳", new String[]{"脾经", "脾", "土", "阴"});
        LIUZHU.put("午", new String[]{"心经", "心", "火", "阴"});
        LIUZHU.put("未", new String[]{"小肠经", "小肠", "火", "阳"});
        LIUZHU.put("申", new String[]{"膀胱经", "膀胱", "水", "阳"});
        LIUZHU.put("酉", new String[]{"肾经", "肾", "水", "阴"});
        LIUZHU.put("戌", new String[]{"心包经", "心包", "火", "阴"});
        LIUZHU.put("亥", new String[]{"三焦经", "三焦", "火", "阳"});
    }

    private static final Map<Character, String> GAN_WUXING = new LinkedHashMap<>();
    private static final Map<Character, String> ZHI_WUXING = new LinkedHashMap<>();

    static {
        String[] gan = {"甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};
        String[] gw = {"木", "木", "火", "火", "土", "土", "金", "金", "水", "水"};
        for (int i = 0; i < gan.length; i++) GAN_WUXING.put(gan[i].charAt(0), gw[i]);
        String[] zhi = {"寅", "卯", "巳", "午", "申", "酉", "亥", "子", "辰", "戌", "丑", "未"};
        String[] zw = {"木", "木", "火", "火", "金", "金", "水", "水", "土", "土", "土", "土"};
        for (int i = 0; i < zhi.length; i++) ZHI_WUXING.put(zhi[i].charAt(0), zw[i]);
    }

    private static final Pattern BIRTH_HOUR = Pattern.compile("\\d{4}-\\d{2}-\\d{2}[ T](\\d{1,2}):(\\d{2})");
    private static final Pattern LUNAR_ZHI = Pattern.compile("([子丑寅卯辰巳午未申酉戌亥])时");
    private static final Pattern BIRTH_MINUTE = Pattern.compile("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}$");

    /**
     * 排盘结果 - 模型入参
     *
     */
    public static PsaModelInputVo project(PsaPalace12ResVo chart, String birth, String gender) {
        PsaModelInputVo vo = new PsaModelInputVo();

        /* 基础标量 */
        vo.set出生(normalizeBirth(birth));
        vo.set性别(nvl(gender));
        vo.set化禄(nvl(chart.get化禄()));
        vo.set化权(nvl(chart.get化权()));
        vo.set化科(nvl(chart.get化科()));
        vo.set化忌(nvl(chart.get化忌()));
        vo.set命宫(nvl(chart.get命宫()));
        vo.set身宫(nvl(chart.get身宫()));
        vo.set五行局(nvl(chart.get五行局()));
        vo.set阴阳(nvl(chart.get阴阳()));
        vo.set命主(nvl(chart.get命主()));
        vo.set身主(nvl(chart.get身主()));
        vo.set紫微星(nvl(chart.get紫微星()));
        vo.set四柱信息(joinFour(chart));
        vo.set农历生辰(nvl(chart.get农历日期()));
        vo.set先天卦(firstToken(chart.get先天卦()));
        vo.set后天卦(firstToken(chart.get后天卦()));

        /* 十二宫 */
        Map<String, PsaModelInputVo.GongModelVo> gongs = new LinkedHashMap<>();
        for (String z : ZHI_ORDER) {
            GongRes g = gongOf(chart, z);
            PsaModelInputVo.GongModelVo gm = new PsaModelInputVo.GongModelVo();
            if (g == null) {
                gm.set宫名("");
                gm.set天干("");
                gm.set大限("");
                gm.set主星("");
                gm.set诸星("");
            } else {
                gm.set宫名(nvl(g.get宫名()).replace("宫", ""));
                gm.set天干(nvl(g.get天干()));
                gm.set大限(nvl(g.get大限()));
                List<String> allStars = g.get诸星() == null ? new ArrayList<String>() : g.get诸星();
                gm.set诸星(String.join("、", allStars));

                // 主星 = 诸星中的十四正曜（保留化曜后缀）
                List<String> mains = new ArrayList<>();
                for (String s : allStars) {
                    if (isBlank(s)) continue;
                    String head = s.trim().split("\\s+")[0];
                    if (MAIN_STARS.contains(head)) {
                        String hua = huaOf(vo, head);
                        mains.add(head + (hua.isEmpty() ? "" : "化" + hua));
                    }
                }
                gm.set主星(String.join("、", mains));
            }
            gongs.put(z, gm);
        }
        vo.set十二宫(gongs);

        /* 流注事实 */
        String shichen = parseShichen(vo.get出生(), vo.get农历生辰());
        String[] lz = shichen == null ? null : LIUZHU.get(shichen);
        vo.set时辰经络(lz == null ? "" : shichen + "时" + lz[0] + "当令");
        vo.set当令脏腑(lz == null ? "" : lz[1]);
        vo.set五行偏盛(wuxingBias(vo.get四柱信息()));

        /* 四化落宫 / 空宫借宫 */
        vo.set四化落宫(huaLuo(vo));
        vo.set空宫借宫(kongGong(vo));
        return vo;
    }

    /**
     * 拼四柱：四柱年/月/日/时 → "年 月 日 时"（去首尾空格）
     */
    private static String joinFour(PsaPalace12ResVo chart) {
        return String.join(" ",
                nvl(chart.get四柱年()), nvl(chart.get四柱月()),
                nvl(chart.get四柱日()), nvl(chart.get四柱时())).trim();
    }

    /**
     * 卦名去空格后缀：{@code "天风姤 巽宫"} → {@code "天风姤"}
     */
    private static String firstToken(String s) {
        if (isBlank(s)) return "";
        return s.trim().split("\\s+")[0];
    }

    /**
     * 出生规范化：补齐到秒，与 c3 训练数据 "YYYY-MM-DD HH:mm:ss" 同构
     */
    private static String normalizeBirth(String s) {
        if (isBlank(s)) return "";
        String v = s.trim();
        return BIRTH_MINUTE.matcher(v).matches() ? v + ":00" : v;
    }

    /**
     * 按地支取宫
     */
    private static GongRes gongOf(PsaPalace12ResVo chart, String z) {
        if (chart == null) return null;
        switch (z) {
            case "子":
                return chart.get子();
            case "丑":
                return chart.get丑();
            case "寅":
                return chart.get寅();
            case "卯":
                return chart.get卯();
            case "辰":
                return chart.get辰();
            case "巳":
                return chart.get巳();
            case "午":
                return chart.get午();
            case "未":
                return chart.get未();
            case "申":
                return chart.get申();
            case "酉":
                return chart.get酉();
            case "戌":
                return chart.get戌();
            case "亥":
                return chart.get亥();
            default:
                return null;
        }
    }

    /**
     * 星 → 化别（禄/权/科/忌），无则空串
     */
    private static String huaOf(PsaModelInputVo vo, String star) {
        if (star.equals(vo.get化禄())) return "禄";
        if (star.equals(vo.get化权())) return "权";
        if (star.equals(vo.get化科())) return "科";
        if (star.equals(vo.get化忌())) return "忌";
        return "";
    }

    /**
     * 时辰：公历小时优先，农历时辰交叉校验；冲突时以公历为准
     */
    private static String parseShichen(String birth, String lunarDate) {
        String fromHour = null;
        Matcher m = BIRTH_HOUR.matcher(nvl(birth));
        if (m.find()) {
            int h = Integer.parseInt(m.group(1)) % 24;
            fromHour = (h >= 23 || h < 1) ? "子" : ZHI_BY_HOUR.charAt((h - 1) / 2) + "";
        }
        String fromText = null;
        Matcher m2 = LUNAR_ZHI.matcher(nvl(lunarDate));
        if (m2.find()) fromText = m2.group(1);
        return fromHour != null ? fromHour : fromText;
    }

    /**
     * 五行偏盛 - 从四柱统计木火土金水，占比≥30% 为偏盛、计数为 0 为偏枯
     */
    private static String wuxingBias(String sizhu) {
        String[] wx = {"木", "火", "土", "金", "水"};
        Map<String, Integer> cnt = new LinkedHashMap<>();
        for (String w : wx) cnt.put(w, 0);
        for (int i = 0; i < nvl(sizhu).length(); i++) {
            char c = sizhu.charAt(i);
            String w = GAN_WUXING.get(c);
            if (w == null) w = ZHI_WUXING.get(c);
            if (w != null) cnt.put(w, cnt.get(w) + 1);
        }
        int total = 0;
        for (int n : cnt.values()) total += n;
        if (total == 0) total = 1;
        List<String> high = new ArrayList<>();
        List<String> low = new ArrayList<>();
        for (String w : wx) {
            if ((double) cnt.get(w) / total >= 0.3) high.add(w);
            if (cnt.get(w) == 0) low.add(w);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(high.isEmpty() ? "五行均衡" : String.join("、", high) + "偏盛");
        if (!low.isEmpty()) sb.append("，").append(String.join("、", low)).append("不见");
        return sb.toString();
    }

    /**
     * 四化落宫："天梁化禄落事业(酉)、…"（按禄权科忌序）
     */
    private static String huaLuo(PsaModelInputVo vo) {
        String[][] hua = {{"禄", vo.get化禄()}, {"权", vo.get化权()},
                {"科", vo.get化科()}, {"忌", vo.get化忌()}};
        List<String> parts = new ArrayList<>();
        for (String[] h : hua) {
            String star = nvl(h[1]);
            if (star.isEmpty()) continue;
            for (String z : ZHI_ORDER) {
                PsaModelInputVo.GongModelVo gm = vo.get十二宫().get(z);
                if (gm == null) continue;
                String desc = nvl(gm.get主星()) + " " + nvl(gm.get诸星());
                if (desc.contains(star)) {
                    parts.add(star + "化" + h[0] + "落" + nvl(gm.get宫名()) + "(" + z + ")");
                    break;
                }
            }
        }
        return String.join("、", parts);
    }

    /**
     * 空宫借宫 - "财帛(丑)空，借对宫未(福德):天同、巨门；…"；无空宫写"无"
     */
    private static String kongGong(PsaModelInputVo vo) {
        List<String> parts = new ArrayList<>();
        for (int i = 0; i < ZHI_ORDER.length; i++) {
            String z = ZHI_ORDER[i];
            PsaModelInputVo.GongModelVo gm = vo.get十二宫().get(z);
            String name = gm == null ? z : nvl(gm.get宫名());
            List<String> mains = gm == null ? new ArrayList<String>() : extractMainStars(gm.get主星());
            if (!mains.isEmpty()) continue; // 非空宫

            String opp = ZHI_ORDER[(i + 6) % 12];
            PsaModelInputVo.GongModelVo og = vo.get十二宫().get(opp);
            String oname = og == null ? opp : nvl(og.get宫名());
            List<String> omains = og == null ? new ArrayList<String>() : extractMainStars(og.get主星());
            if (!omains.isEmpty()) {
                List<String> two = omains.subList(0, Math.min(2, omains.size()));
                parts.add(name + "(" + z + ")空，借对宫" + opp + "(" + oname + "):" + String.join("、", two));
            } else {
                parts.add(name + "(" + z + ")空，对宫" + opp + "(" + oname + ")亦空");
            }
        }
        return parts.isEmpty() ? "无" : String.join("；", parts);
    }

    /**
     * 从主星串按出现顺序提取十四正曜纯星名（去化曜后缀）
     */
    private static List<String> extractMainStars(String mainStarStr) {
        List<String> out = new ArrayList<>();
        if (isBlank(mainStarStr)) return out;
        List<int[]> hits = new ArrayList<>();
        for (int i = 0; i < MAIN_STARS.size(); i++) {
            int pos = mainStarStr.indexOf(MAIN_STARS.get(i));
            if (pos >= 0) hits.add(new int[]{pos, i});
        }
        hits.sort(Comparator.comparingInt(a -> a[0]));
        for (int[] h : hits) out.add(MAIN_STARS.get(h[1]));
        return out;
    }

    private static String nvl(String s) {
        return s == null ? "" : s;
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
