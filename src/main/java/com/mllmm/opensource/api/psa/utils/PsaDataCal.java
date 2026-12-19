package com.mllmm.opensource.api.psa.utils;

import cn.hutool.core.collection.CollectionUtil;
import com.mllmm.opensource.api.psa.model.vo.PsaResVo;
import com.mllmm.opensource.api.psa.model.vo.StartSmallLimitVo;
import com.mllmm.opensource.api.psa.model.vo.response.*;
import com.mllmm.opensource.api.utils.GlobalCons;
import com.mllmm.opensource.api.utils.StringUtils;
import org.apache.commons.collections4.map.MultiValueMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 数据转换
 *
 * @author mango
 * {@code @date} 2024/6/27 8:17
 */
public class PsaDataCal {


    /**
     * 空格分隔符
     */
    private static final String SPACE_SPLIT = " ";

    /**
     * 小限连接符
     */
    private static final String XIAO_XIAN_SPLIT = ",";

    /**
     * 逗号分隔符
     */
    private static final String PIAO = ",";

    /**
     * 补天伤、天使二星
     * <p>
     * 依《紫微斗数全书》安天伤天使诀：天伤恒定落交友宫、天使恒定落疾厄宫，
     * 与命宫无关（与响应顶层「天伤=交友 / 天使=疾厄」口径一致）。
     */
    protected static void addTianShiTianShang(String gongName, List<String> resultList) {

        if (gongName.contains(PsaCons.JIAO_YOU)) {
            resultList.add(PsaCons.TIAN_SHANG_STAR);

        } else if (gongName.contains(PsaCons.JI_E)) {
            resultList.add(PsaCons.ANGEL_STAR);
        }
    }

    /**
     * 组装四星
     */
    protected static List<String> assembleFourStars(Map<String, String> countFourStars, String palaceIndex, List<String> resultIndex) {

        String sanTaiIndex = countFourStars.get(PsaCons.SAN_TAI_STAR);

        if (sanTaiIndex != null && sanTaiIndex.equals(palaceIndex)) {
            resultIndex.add(PsaCons.SAN_TAI_STAR);
        }
        String baZuoIndex = countFourStars.get(PsaCons.BA_ZUO_STAR);
        if (baZuoIndex != null && baZuoIndex.equals(palaceIndex)) {
            resultIndex.add(PsaCons.BA_ZUO_STAR);
        }
        String enGuangIndex = countFourStars.get(PsaCons.EN_GUANG_STAR);
        if (enGuangIndex != null && enGuangIndex.equals(palaceIndex)) {
            resultIndex.add(PsaCons.EN_GUANG_STAR);
        }

        String tianGuiIndex = countFourStars.get(PsaCons.TIAN_GUI_STAR);
        if (tianGuiIndex != null && tianGuiIndex.equals(palaceIndex)) {
            resultIndex.add(PsaCons.TIAN_GUI_STAR);
        }
        return resultIndex;
    }


    /**
     * 十二宫计算的共享上下文
     * <p>
     * 原实现为十二地支各写一个 get*GongData 方法，方法体内每次都要重算
     * 「宫名归属 / 星曜表 / 大限表 / 小限表」，单次排盘需重复计算 12 遍；
     * 现改为一次性构建上下文，逐宫只做取值与组装。
     */
    public static class GongContext {

        /** 地支 → 宫名 */
        private final Map<String, Object> gong12BelongTo;

        /** 地支 → 诸星（含庙旺、四化） */
        private final MultiValueMap<String, String> gong12Stars;

        /** 地支 → 大限 */
        private final Map<String, Object> maximumLimit;

        /** 地支 → 小限 */
        private final Map<String, String> smallLimit;

        /** 十二宫宫干表 */
        private final YearHDecidePalace12 tianGan;

        /** 身宫地支 */
        private final String shenGong;

        /** 紫微星所在地支 */
        private final String purpleStar;

        /** 紫微星所带四化 */
        private final String siHuaInPurpleStar;

        /** 三台、八座、恩光、天贵落宫 */
        private final Map<String, String> countFourStars;

        private GongContext(PsaResVo arrangeVo, String purpleStar, String siHuaInPurpleStar,
                            Map<String, String> countFourStars) {
            this.gong12BelongTo = getGong12BelongTo(arrangeVo);
            this.gong12Stars = getGong12Stars(arrangeVo);
            this.maximumLimit = arrangeMaximumLimit(arrangeVo);
            this.smallLimit = buildSmallLimit(arrangeVo);
            this.tianGan = arrangeVo.get天干在十二宫();
            this.shenGong = arrangeVo.get身宫();
            this.purpleStar = purpleStar;
            this.siHuaInPurpleStar = siHuaInPurpleStar;
            this.countFourStars = countFourStars;
        }
    }

    /**
     * 构建十二宫计算上下文（单次排盘只调一次）
     */
    public static GongContext buildGongContext(PsaResVo arrangeVo, String purpleStar,
                                               String siHuaInPurpleStar, Map<String, String> countFourStars) {
        return new GongContext(arrangeVo, purpleStar, siHuaInPurpleStar, countFourStars);
    }

    /**
     * 取单个地支宫的排盘结果
     *
     * @param ctx        十二宫共享上下文
     * @param gongBranch 地支（子/丑/…/亥）
     * @return 该宫数据
     */
    public static GongRes getGongData(GongContext ctx, String gongBranch) {

        GongRes res = new GongRes();

        // 宫名
        String gongName = (String) ctx.gong12BelongTo.get(gongBranch);
        res.set宫名(gongName);

        // 宫干
        res.set天干(ctx.tianGan.getByBranch(gongBranch));

        // 诸星：天伤天使 → 紫微（若落本宫） → 本宫星曜 → 三台八座恩光天贵
        List<String> resultList = new ArrayList<>();
        addTianShiTianShang(gongName, resultList);

        if (gongBranch.equals(ctx.purpleStar)) {
            String purpleStarX = PsaCons.PURPLE_STAR + SPACE_SPLIT + PURPLE_BRIGHTNESS[branchIndex(gongBranch)];
            if (StringUtils.isNotBlank(ctx.siHuaInPurpleStar)) {
                purpleStarX = purpleStarX + SPACE_SPLIT + ctx.siHuaInPurpleStar;
            }
            resultList.add(purpleStarX);
        }

        List<String> list = (List<String>) ctx.gong12Stars.get(gongBranch);
        if (CollectionUtil.isNotEmpty(list)) {
            resultList.addAll(list);
        }

        assembleFourStars(ctx.countFourStars, gongBranch, resultList);
        res.set诸星(resultList);

        // 大限
        res.set大限((String) ctx.maximumLimit.get(gongBranch));

        // 小限
        res.set小限(ctx.smallLimit.getOrDefault(gongBranch, GlobalCons.NULL_STR));

        // 是否身宫
        if (gongBranch.equals(ctx.shenGong)) {
            res.set是否身宫(true);
        }

        return res;
    }

    /**
     * 地支 → 小限（每个地支取前 5 个年龄，逗号分隔）
     */
    private static Map<String, String> buildSmallLimit(PsaResVo arrangeVo) {

        Map<String, String> map = new HashMap<>();

        StartSmallLimit smallLimit = arrangeVo.get起小限();
        if (smallLimit == null || CollectionUtil.isEmpty(smallLimit.getVos())) {
            return map;
        }

        smallLimit.getVos().forEach(vo -> {
            String xiaoXian = vo.getXiaoXian();
            if (xiaoXian == null) {
                return;
            }
            String[] split = xiaoXian.split(XIAO_XIAN_SPLIT);
            if (split.length >= 5) {
                map.put(vo.getZhiGong(), split[0] + PIAO + split[1] + PIAO + split[2] + PIAO + split[3] + PIAO + split[4]);
            }
        });

        return map;
    }

    /**
     * 定12宫（地支 → 宫名）
     */
    private static Map<String, Object> getGong12BelongTo(PsaResVo arrangeVo) {

        Map<String, Object> map = new HashMap<>();

        map.put(arrangeVo.get命宫(), "命宫");
        map.put(arrangeVo.get事业(), "事业");
        map.put(arrangeVo.get兄弟(), "兄弟");
        map.put(arrangeVo.get夫妻(), "夫妻");
        map.put(arrangeVo.get交友(), "交友");
        map.put(arrangeVo.get父母(), "父母");
        map.put(arrangeVo.get田宅(), "田宅");
        map.put(arrangeVo.get疾厄(), "疾厄");
        map.put(arrangeVo.get福德(), "福德");
        map.put(arrangeVo.get子女(), "子女");
        map.put(arrangeVo.get财帛(), "财帛");
        map.put(arrangeVo.get迁移(), "迁移");

        return map;
    }

    /**
     * 地支顺序（子=0 … 亥=11）
     */
    public static final String[] BRANCHES = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};

    /**
     * 紫微星在十二地支宫的庙旺（下标同 {@link #BRANCHES}，子→亥），与十四主星亮度表一致
     */
    private static final String[] PURPLE_BRIGHTNESS = {"平", "庙", "旺", "旺", "得", "旺", "庙", "庙", "旺", "旺", "得", "旺"};

    /**
     * 天干顺序（甲=0 … 癸=9）
     */
    private static final String[] STEMS = {"甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};

    /**
     * 取地支序（子=0 … 亥=11），非地支返回 -1
     */
    public static int branchIndex(String branch) {
        for (int i = 0; i < BRANCHES.length; i++) {
            if (BRANCHES[i].equals(branch)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 取天干序（甲=0 … 癸=9），非天干返回 -1
     */
    private static int stemIndex(String stem) {
        for (int i = 0; i < STEMS.length; i++) {
            if (STEMS[i].equals(stem)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 地支顺行 steps 位（模 12），基准地支非法时返回 null
     */
    public static String shiftBranch(String base, int steps) {
        int idx = branchIndex(base);
        if (idx < 0) {
            return null;
        }
        return BRANCHES[((idx + steps) % 12 + 12) % 12];
    }

    /**
     * 安「天才、天寿、截路、空亡、旬空」五颗年系杂曜
     * <p>
     * 口诀与落宫口径（与《紫微斗数全书》一致）：
     * <ul>
     *   <li>天才：由命宫起子、顺数至生年支；</li>
     *   <li>天寿：由身宫起子、顺数至生年支；</li>
     *   <li>截路 / 空亡：按生年干，甲己→申酉、乙庚→午未、丙辛→辰巳、丁壬→寅卯、戊癸→子丑，
     *       前者为截路、后者为空亡；</li>
     *   <li>旬空：旬中空亡，由生年干支推旬位，再对齐年支阴阳取同阴阳之宫。</li>
     * </ul>
     *
     * @param mingGong 命宫地支
     * @param shenGong 身宫地支
     * @param yearH    年干
     * @param yearE    年支
     * @return 星名 → 所在地支；入参不合法时返回空 Map
     */
    public static Map<String, String> getExtraYearStars(String mingGong, String shenGong, String yearH, String yearE) {

        Map<String, String> map = new HashMap<>();

        int yearEBranchIdx = branchIndex(yearE);
        int yearHIdx = stemIndex(yearH);
        if (yearEBranchIdx < 0 || yearHIdx < 0) {
            return map;
        }

        // 天才 / 天寿
        map.put(PsaCons.TIAN_CAI_STAR, shiftBranch(mingGong, yearEBranchIdx));
        map.put(PsaCons.TIAN_SHOU_STAR, shiftBranch(shenGong, yearEBranchIdx));

        // 截路 / 空亡
        map.put(PsaCons.JIE_LU_STAR, new String[]{"申", "午", "辰", "寅", "子"}[yearHIdx % 5]);
        map.put(PsaCons.KONG_WANG_STAR, new String[]{"酉", "未", "巳", "卯", "丑"}[yearHIdx % 5]);

        // 旬空
        int xunKongIdx = ((yearEBranchIdx + STEMS.length - 1 - yearHIdx + 1) % 12 + 12) % 12;
        if (yearEBranchIdx % 2 != xunKongIdx % 2) {
            xunKongIdx = (xunKongIdx + 1) % 12;
        }
        map.put(PsaCons.XUN_KONG_STAR, BRANCHES[xunKongIdx]);

        return map;
    }

    /**
     * 安「解神」星（月系）：由生月推落宫，正月/二月→申、三月/四月→戌、五月/六月→子、
     * 七月/八月→寅、九月/十月→辰、冬月/腊月→午。
     *
     * @param monthOfBirth 生月（阴历数字，1~12）
     * @return 所在地支；入参不合法时返回 null
     */
    public static String getYueJieShen(String monthOfBirth) {
        try {
            int monthIdx = Integer.parseInt(monthOfBirth) - 1;
            if (monthIdx < 0 || monthIdx > 11) {
                return null;
            }
            return new String[]{"申", "戌", "子", "寅", "辰", "午"}[monthIdx / 2];
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 星曜入宫（地支键为空则跳过，避免空键污染星曜表）
     */
    private static void putStar(MultiValueMap<String, String> map, String branch, String starName, Map<String, String> siHua) {
        if (branch == null || branch.isEmpty()) {
            return;
        }
        map.put(branch, generateSiHua(starName, siHua));
    }

    /**
     * 拼接四化：星曜若在本年干四化表内，输出「星名 化X」，否则原样输出星名。
     *
     * <p>形如 {@code "武曲 化权"}；后续 {@link #generateMiaoWangLiXian} 会把庙旺
     * 插到星名与四化之间，得到 {@code "武曲 旺 化权"}。</p>
     *
     * @param starName 星名
     * @param siHua    星名 → 四化（化禄/化权/化科/化忌）
     * @return 带四化后缀的星曜串
     */
    private static String generateSiHua(String starName, Map<String, String> siHua) {

        String hua = siHua.get(starName);
        if (StringUtils.isBlank(hua)) {
            return starName;
        }
        return starName + SPACE_SPLIT + hua;
    }

    public static MultiValueMap<String, String> getGong12Stars(PsaResVo arrangeVo) {

        // 紫微安诸星
        SPSDecideStars ziWeiStars = arrangeVo.get紫微定诸星();

        // 天府定诸星
        TianFuStars tianFuStars = arrangeVo.get天府定诸星();

        // 生时定诸星
        HourOfBirthStars shengShiStars = arrangeVo.get生时定诸星();

        // 生月定诸星
        MonthOfBirthStars shengYueStars = arrangeVo.get生月定诸星();

        // 年干定诸星
        YearHStars nianGanStars = arrangeVo.get年干定诸星();

        // 年支定诸星
        YearEStars nianZhiStars = arrangeVo.get年支定诸星();

        Map<String, String> siHua = new HashMap<>();
        siHua.put(nianGanStars.get化禄(), PsaCons.LU);
        siHua.put(nianGanStars.get化权(), PsaCons.QUAN);
        siHua.put(nianGanStars.get化科(), PsaCons.KE);
        siHua.put(nianGanStars.get化忌(), PsaCons.JI);


        MultiValueMap<String, String> multiValueMap = new MultiValueMap<>();

        // 紫微定诸星
        putStar(multiValueMap, ziWeiStars.get天府星(), "天府", siHua);
        putStar(multiValueMap, ziWeiStars.get天机星(), "天机", siHua);
        putStar(multiValueMap, ziWeiStars.get太阳星(), "太阳", siHua);
        putStar(multiValueMap, ziWeiStars.get武曲星(), "武曲", siHua);
        putStar(multiValueMap, ziWeiStars.get廉贞星(), "廉贞", siHua);
        putStar(multiValueMap, ziWeiStars.get天同星(), "天同", siHua);

        // 天府定诸星
        putStar(multiValueMap, tianFuStars.get七杀(), "七杀", siHua);
        putStar(multiValueMap, tianFuStars.get破军(), "破军", siHua);
        putStar(multiValueMap, tianFuStars.get太阴(), "太阴", siHua);
        putStar(multiValueMap, tianFuStars.get巨门(), "巨门", siHua);
        putStar(multiValueMap, tianFuStars.get天相(), "天相", siHua);
        putStar(multiValueMap, tianFuStars.get天梁(), "天梁", siHua);
        putStar(multiValueMap, tianFuStars.get贪狼(), "贪狼", siHua);

        // 生时定诸星
        putStar(multiValueMap, shengShiStars.get文昌(), "文昌", siHua);
        putStar(multiValueMap, shengShiStars.get文曲(), "文曲", siHua);
        putStar(multiValueMap, shengShiStars.get火星(), "火星", siHua);
        putStar(multiValueMap, shengShiStars.get铃星(), "铃星", siHua);
        putStar(multiValueMap, shengShiStars.get地劫(), "地劫", siHua);
        putStar(multiValueMap, shengShiStars.get地空(), "地空", siHua);
        putStar(multiValueMap, shengShiStars.get台辅(), "台辅", siHua);
        putStar(multiValueMap, shengShiStars.get封诰(), "封诰", siHua);

        // 生月定诸星
        putStar(multiValueMap, shengYueStars.get左辅(), "左辅", siHua);
        putStar(multiValueMap, shengYueStars.get右弼(), "右弼", siHua);
        putStar(multiValueMap, shengYueStars.get天刑(), "天刑", siHua);
        putStar(multiValueMap, shengYueStars.get天姚(), "天姚", siHua);
        putStar(multiValueMap, shengYueStars.get天巫(), "天巫", siHua);
        putStar(multiValueMap, shengYueStars.get天月(), "天月", siHua);
        putStar(multiValueMap, shengYueStars.get阴煞(), "阴煞", siHua);
        // 解神（月系）
        putStar(multiValueMap, shengYueStars.get解神(), PsaCons.JIE_SHEN_STAR, siHua);

        // 年干定诸星
        putStar(multiValueMap, nianGanStars.get禄存(), "禄存", siHua);
        putStar(multiValueMap, nianGanStars.get擎羊(), "擎羊", siHua);
        putStar(multiValueMap, nianGanStars.get陀罗(), "陀罗", siHua);
        putStar(multiValueMap, nianGanStars.get天魁(), "天魁", siHua);
        putStar(multiValueMap, nianGanStars.get天钺(), "天钺", siHua);
        putStar(multiValueMap, nianGanStars.get天官(), "天官", siHua);
        putStar(multiValueMap, nianGanStars.get天福(), "天福", siHua);
        putStar(multiValueMap, nianGanStars.get天厨(), "天厨", siHua);

        // 年支定诸星
        putStar(multiValueMap, nianZhiStars.get天马(), "天马", siHua);
        // 年解（年系）
        putStar(multiValueMap, nianZhiStars.get年解(), PsaCons.NIAN_JIE_STAR, siHua);
        putStar(multiValueMap, nianZhiStars.get天哭(), "天哭", siHua);
        putStar(multiValueMap, nianZhiStars.get天虚(), "天虚", siHua);
        putStar(multiValueMap, nianZhiStars.get龙池(), "龙池", siHua);
        putStar(multiValueMap, nianZhiStars.get凤阁(), "凤阁", siHua);
        putStar(multiValueMap, nianZhiStars.get红鸾(), "红鸾", siHua);
        putStar(multiValueMap, nianZhiStars.get天喜(), "天喜", siHua);
        putStar(multiValueMap, nianZhiStars.get孤辰(), "孤辰", siHua);
        putStar(multiValueMap, nianZhiStars.get寡宿(), "寡宿", siHua);
        putStar(multiValueMap, nianZhiStars.get蜚廉(), "蜚廉", siHua);
        putStar(multiValueMap, nianZhiStars.get破碎(), "破碎", siHua);
        putStar(multiValueMap, nianZhiStars.get天空(), "天空", siHua);
        putStar(multiValueMap, nianZhiStars.get月德(), "月德", siHua);
        // 天才 / 天寿 / 截路 / 空亡 / 旬空
        putStar(multiValueMap, nianZhiStars.get天才(), PsaCons.TIAN_CAI_STAR, siHua);
        putStar(multiValueMap, nianZhiStars.get天寿(), PsaCons.TIAN_SHOU_STAR, siHua);
        putStar(multiValueMap, nianZhiStars.get截路(), PsaCons.JIE_LU_STAR, siHua);
        putStar(multiValueMap, nianZhiStars.get空亡(), PsaCons.KONG_WANG_STAR, siHua);
        putStar(multiValueMap, nianZhiStars.get旬空(), PsaCons.XUN_KONG_STAR, siHua);

        return generateMiaoWangLiXian(multiValueMap);
    }


    /**
     * 拼接星名 庙旺...
     */
    private static MultiValueMap<String, String> generateMiaoWangLiXian(MultiValueMap<String, String> multiValueMap) {

        MultiValueMap<String, String> resultMap = new MultiValueMap<>();

        // 子
        List<String> doList = (List<String>) multiValueMap.get(PsaCons.ZI);
        splicingZiMiaoWang(resultMap, doList);

        // 丑
        List<String> chouList = (List<String>) multiValueMap.get(PsaCons.CHOU);
        splicingChouMiaoWang(resultMap, chouList);

        // 寅
        List<String> yinList = (List<String>) multiValueMap.get(PsaCons.YIN);
        splicingYinMiaoWang(resultMap, yinList);

        // 卯
        List<String> maoList = (List<String>) multiValueMap.get(PsaCons.MAO);
        splicingMaoMiaoWang(resultMap, maoList);

        // 辰
        List<String> chenList = (List<String>) multiValueMap.get(PsaCons.CHEN);
        splicingChenMiaoWang(resultMap, chenList);

        // 巳
        List<String> siList = (List<String>) multiValueMap.get(PsaCons.SI);
        splicingSiMiaoWang(resultMap, siList);

        // 午
        List<String> wuList = (List<String>) multiValueMap.get(PsaCons.WU);
        splicingWuMiaoWang(resultMap, wuList);

        // 未
        List<String> weiList = (List<String>) multiValueMap.get(PsaCons.WEI);
        splicingWeiMiaoWang(resultMap, weiList);

        // 申
        List<String> shenList = (List<String>) multiValueMap.get(PsaCons.SHEN);
        splicingShenMiaoWangLi(resultMap, shenList);

        // 酉
        List<String> youList = (List<String>) multiValueMap.get(PsaCons.YOU);
        splicingYouMiaoWang(resultMap, youList);

        // 戌
        List<String> xuList = (List<String>) multiValueMap.get(PsaCons.XU);
        splicingXuMiaoWang(resultMap, xuList);

        // 亥
        List<String> haiList = (List<String>) multiValueMap.get(PsaCons.HAI);
        splicingHaiMiaoWang(resultMap, haiList);


        return resultMap;
    }

    /**
     * 分割四化获取星名
     */
    private static String doStrGetStarName(String str) {

        if (str.contains(PsaCons.QUAN) || str.contains(PsaCons.LU) || str.contains(PsaCons.KE) || str.contains(PsaCons.JI)) {
            return str.split(SPACE_SPLIT)[0];
        }
        return str;
    }

    /**
     * 拼接四化 科权禄忌
     */
    private static String doStrGetStarSiHua(String str) {

        if (str.contains(PsaCons.QUAN) || str.contains(PsaCons.LU) || str.contains(PsaCons.KE) || str.contains(PsaCons.JI)) {

            return str.split(SPACE_SPLIT)[1];
        }
        return null;
    }

    /**
     * 子宫庙旺...
     */
    protected static void splicingZiMiaoWang(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                String siHua = doStrGetStarSiHua(str);
                str = doStrGetStarName(str);

                switch (str) {
                    case "天机":
                    case "天府":
                    case "太阴":
                    case "天相":
                    case "天梁":
                    case "破军":
                    case "禄存":
                    case "右弼":
                    case "天贵":
                    case "凤阁":
                    case "年解":

                        if (siHua != null) {
                            resultMap.put(PsaCons.ZI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.ZI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }

                        break;
                    case "武曲":
                    case "天同":
                    case "贪狼":
                    case "巨门":
                    case "七杀":
                    case "天魁":
                    case "左辅":
                    case "大耗":
                    case "龙池":
                    case "天喜":
                        if (siHua != null) {
                            resultMap.put(PsaCons.ZI, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.ZI, str + SPACE_SPLIT + "旺");
                        }

                        break;
                    case "文昌":
                    case "文曲":
                        if (siHua != null) {
                            resultMap.put(PsaCons.ZI, str + SPACE_SPLIT + "得" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.ZI, str + SPACE_SPLIT + "得");
                        }

                        break;
                    case "紫微":
                    case "廉贞":
                    case "三台":
                    case "天刑":
                    case "地空":
                    case "天哭":

                        if (siHua != null) {
                            resultMap.put(PsaCons.ZI, str + SPACE_SPLIT + "平" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.ZI, str + SPACE_SPLIT + "平");
                        }

                        break;
                    case "太阳":
                    case "擎羊":
                    case "火星":
                    case "铃星":
                    case "天伤":
                    case "截空":
                    case "咸池":
                    case "天姚":
                    case "天空":
                    case "副截":
                    case "旬空":
                    case "八座":
                    case "天使":
                    case "天虚":
                        if (siHua != null) {
                            resultMap.put(PsaCons.ZI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.ZI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }
                        break;
                    default:
                        resultMap.put(PsaCons.ZI, str);
                        break;
                }
            });
        }


    }

    /**
     * 丑宫庙旺...
     */
    protected static void splicingChouMiaoWang(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                String siHua = doStrGetStarSiHua(str);
                str = doStrGetStarName(str);

                switch (str) {
                    case "紫微":
                    case "武曲":
                    case "天府":
                    case "太阴":
                    case "贪狼":
                    case "天相":
                    case "七杀":
                    case "文昌":
                    case "文曲":
                    case "擎羊":
                    case "陀罗":
                    case "天哭":
                    case "天虚":
                    case "三台":
                    case "八座":
                    case "天德":
                    case "左辅":
                    case "右弼":

                        if (siHua != null) {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }

                        break;
                    case "天梁":
                    case "破军":
                    case "天魁":

                        if (siHua != null) {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + "旺");
                        }


                        break;
                    case "火星":
                    case "铃星":
                    case "年解":

                        if (siHua != null) {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + "得" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + "得");
                        }


                        break;
                    case "廉贞":

                        if (siHua != null) {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + "利" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + "利");
                        }

                        break;

                    case "太阳":
                    case "天同":
                    case "巨门":
                    case "天姚":
                    case "寡宿":
                    case "龙池":
                    case "截空":
                    case "副旬":
                    case "天空":
                        if (siHua != null) {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + "不" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + "不");
                        }

                        break;
                    case "天机":
                    case "红鸾":
                    case "天喜":
                    case "华盖":
                    case "破碎":
                    case "天使":
                    case "地空":
                        if (siHua != null) {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHOU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }
                        break;
                    default:
                        resultMap.put(PsaCons.CHOU, str);
                        break;
                }
            });
        }


    }

    /**
     * 寅宫庙旺...
     */
    protected static void splicingYinMiaoWang(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                String siHua = doStrGetStarSiHua(str);
                str = doStrGetStarName(str);

                switch (str) {

                    case "廉贞":
                    case "天府":
                    case "巨门":
                    case "天相":
                    case "天梁":
                    case "七杀":
                    case "禄存":
                    case "火星":
                    case "铃星":
                    case "八座":
                    case "天才":
                    case "左辅":
                    case "天喜":

                        if (siHua != null) {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }


                        break;
                    case "紫微":
                    case "太阳":
                    case "太阴":
                    case "天钺":
                    case "天姚":
                    case "右弼":
                    case "天福":
                    case "天马":
                    case "红鸾":

                        if (siHua != null) {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + "旺");
                        }


                        break;
                    case "天机":
                    case "武曲":
                    case "破军":

                        if (siHua != null) {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + "得" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + "得");
                        }

                        break;
                    case "天同":

                        if (siHua != null) {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + "利" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + "利");
                        }

                        break;
                    case "贪狼":
                    case "文曲":
                    case "天伤":
                    case "天德":
                    case "天使":
                    case "恩光":
                    case "天哭":
                    case "孤辰":
                    case "龙池":


                        if (siHua != null) {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + "平" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + "平");
                        }

                        break;

                    case "文昌":
                    case "陀罗":
                    case "天空":
                    case "大耗":
                    case "截空":

                        if (siHua != null) {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YIN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }

                        break;
                    default:
                        resultMap.put(PsaCons.YIN, str);
                        break;
                }
            });
        }


    }

    /**
     * 卯宫庙旺...
     */
    protected static void splicingMaoMiaoWang(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                String siHua = doStrGetStarSiHua(str);
                str = doStrGetStarName(str);

                switch (str) {

                    case "太阳":
                    case "天梁":
                    case "巨门":
                    case "禄存":
                    case "天魁":
                    case "年解":
                    case "龙池":
                    case "恩光":
                    case "红鸾":
                    case "天虚":
                    case "天刑":
                        if (siHua != null) {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }

                        break;
                    case "紫微":
                    case "天机":
                    case "七杀":
                    case "文曲":
                    case "天喜":
                    case "天贵":
                    case "天官":
                    case "凤阁":
                        if (siHua != null) {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + "旺");
                        }

                        break;
                    case "天府":

                        if (siHua != null) {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + "得" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + "得");
                        }

                        break;

                    case "武曲":
                    case "贪狼":
                    case "文昌":
                    case "火星":
                    case "铃星":

                        if (siHua != null) {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + "利" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + "利");
                        }

                        break;
                    case "天同":
                    case "廉贞":
                    case "地空":
                    case "八座":
                    case "天福":
                    case "地劫":
                    case "咸池":
                    case "副截":

                        if (siHua != null) {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + "平" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + "平");
                        }

                        break;

                    case "太阴":
                    case "天相":
                    case "破军":
                    case "擎羊":
                    case "左辅":
                    case "天伤":
                    case "右弼":

                        if (siHua != null) {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.MAO, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }

                        break;
                    default:
                        resultMap.put(PsaCons.MAO, str);
                        break;
                }
            });
        }


    }

    /**
     * 辰宫庙旺...
     */
    protected static void splicingChenMiaoWang(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                String siHua = doStrGetStarSiHua(str);
                str = doStrGetStarName(str);

                switch (str) {

                    case "武曲":
                    case "天府":
                    case "贪狼":
                    case "天梁":
                    case "七杀":
                    case "擎羊":
                    case "陀罗":
                    case "华盖":
                    case "解神":
                    case "天德":
                    case "恩光":
                    case "左辅":
                    case "红鸾":
                    case "三台":
                    case "龙池":
                    case "天寿":
                    case "右弼":
                        if (siHua != null) {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }

                        break;
                    case "太阳":
                    case "破军":
                    case "天官":
                    case "八座":

                        if (siHua != null) {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + "旺");
                        }

                        break;
                    case "紫微":
                    case "天相":
                    case "文昌":
                    case "文曲":
                        if (siHua != null) {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + "得" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + "得");
                        }

                        break;

                    case "天机":
                    case "廉贞":

                        if (siHua != null) {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + "利" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + "利");
                        }

                        break;
                    case "天同":
                    case "大耗":
                    case "天刑":

                        if (siHua != null) {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + "平" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + "平");
                        }

                        break;

                    case "太阴":
                    case "巨门":
                    case "火星":
                    case "铃星":
                    case "地劫":
                    case "天喜":
                    case "天使":
                    case "天姚":
                    case "寡宿":
                    case "副旬":
                    case "地空":
                    case "天虚":
                    case "凤阁":

                        if (siHua != null) {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.CHEN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }

                        break;

                    default:
                        resultMap.put(PsaCons.CHEN, str);
                        break;
                }
            });
        }


    }

    /**
     * 巳宫庙旺...
     */
    protected static void splicingSiMiaoWang(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                String siHua = doStrGetStarSiHua(str);
                str = doStrGetStarName(str);

                switch (str) {
                    case "天同":
                    case "文昌":
                    case "文曲":
                    case "禄存":
                    case "凤阁":
                    case "天喜":
                    case "八座":
                    case "天空":
                    case "旬空":
                    case "地空":
                    case "天才":

                        if (siHua != null) {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }

                        break;
                    case "太阳":
                    case "紫微":
                    case "巨门":
                    case "天钺":
                    case "年解":
                    case "天虚":
                    case "天福":
                    case "红鸾":

                        if (siHua != null) {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + "旺");
                        }


                        break;
                    case "天府":
                    case "天相":
                    case "火星":
                    case "铃星":


                        if (siHua != null) {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + "得" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + "得");
                        }


                        break;
                    case "地劫":
                    case "天哭":
                    case "天使":
                        if (siHua != null) {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + "不" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + "不");
                        }


                        break;

                    case "天机":
                    case "武曲":
                    case "七杀":
                    case "破军":
                    case "左辅":
                    case "右弼":
                    case "恩光":
                    case "天姚":
                    case "天马":
                    case "天寿":

                        if (siHua != null) {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + "平" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + "平");
                        }

                        break;

                    case "廉贞":
                    case "太阴":
                    case "贪狼":
                    case "陀罗":
                    case "孤辰":
                    case "天刑":
                    case "龙池":
                    case "破碎":
                    case "大耗":
                    case "天梁":

                        if (siHua != null) {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }
                        break;

                    default:
                        resultMap.put(PsaCons.SI, str);
                        break;
                }
            });
        }


    }

    /**
     * 午宫庙旺...
     */
    protected static void splicingWuMiaoWang(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                String siHua = doStrGetStarSiHua(str);
                str = doStrGetStarName(str);

                switch (str) {
                    case "紫微":
                    case "天机":
                    case "天相":
                    case "天梁":
                    case "破军":
                    case "禄存":
                    case "火星":
                    case "铃星":
                    case "天魁":
                    case "地空":
                    case "天空":
                    case "副截":
                    case "截空":
                    case "年解":
                    case "解神":
                    case "恩光":
                    case "地劫":
                    case "天官":

                        if (siHua != null) {
                            resultMap.put(PsaCons.WU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }


                        break;

                    case "太阳":
                    case "武曲":
                    case "天府":
                    case "贪狼":
                    case "巨门":
                    case "七杀":
                    case "右弼":
                    case "大耗":
                    case "红鸾":
                    case "天德":

                        if (siHua != null) {
                            resultMap.put(PsaCons.WU, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WU, str + SPACE_SPLIT + "旺");
                        }
                        break;

                    case "廉贞":
                    case "天寿":
                    case "凤阁":
                    case "天福":
                    case "天虚":
                    case "天刑":

                        if (siHua != null) {
                            resultMap.put(PsaCons.WU, str + SPACE_SPLIT + "平" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WU, str + SPACE_SPLIT + "平");
                        }

                        break;
                    case "太阴":

                        if (siHua != null) {
                            resultMap.put(PsaCons.WU, str + SPACE_SPLIT + "不" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WU, str + SPACE_SPLIT + "不");
                        }

                        break;

                    case "天同":
                    case "文昌":
                    case "文曲":
                    case "擎羊":
                    case "咸池":
                    case "天哭":

                        if (siHua != null) {
                            resultMap.put(PsaCons.WU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }
                        break;

                    default:
                        resultMap.put(PsaCons.WU, str);
                        break;
                }
            });
        }
    }

    /**
     * 未宫庙旺...
     */
    protected static void splicingWeiMiaoWang(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                String siHua = doStrGetStarSiHua(str);
                str = doStrGetStarName(str);

                switch (str) {

                    case "紫微":
                    case "武曲":
                    case "天府":
                    case "贪狼":
                    case "七杀":
                    case "擎羊":
                    case "陀罗":
                    case "左辅":
                    case "右弼":
                    case "截空":
                    case "副截":
                    case "天德":

                        if (siHua != null) {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }


                        break;

                    case "天梁":
                    case "破军":
                    case "文曲":
                    case "天钺":
                    case "天贵":
                    case "天寿":
                    case "天姚":
                        if (siHua != null) {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + "旺");
                        }

                        break;

                    case "太阳":
                    case "天相":

                        if (siHua != null) {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + "得" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + "得");
                        }

                        break;

                    case "廉贞":
                    case "文昌":
                    case "火星":
                    case "铃星":

                        if (siHua != null) {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + "利" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + "利");
                        }
                        break;

                    case "太阴":
                    case "天同":
                    case "巨门":
                    case "地劫":
                    case "寡宿":

                        if (siHua != null) {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + "不" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + "不");
                        }
                        break;

                    case "天哭":
                    case "地空":
                    case "天才":
                    case "大耗":

                        if (siHua != null) {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + "平" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + "平");
                        }
                        break;

                    case "天机":
                    case "天喜":
                    case "红鸾":
                    case "天空":
                    case "天刑":
                    case "华盖":
                    case "天虚":

                        if (siHua != null) {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.WEI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }

                        break;

                    default:
                        resultMap.put(PsaCons.WEI, str);
                        break;
                }
            });
        }


    }


    /**
     * 申宫庙旺...
     */
    protected static void splicingShenMiaoWangLi(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                String siHua = doStrGetStarSiHua(str);
                str = doStrGetStarName(str);

                switch (str) {

                    case "廉贞":
                    case "巨门":
                    case "天相":
                    case "七杀":
                    case "禄存":
                    case "天钺":
                    case "天才":
                    case "红鸾":
                    case "天福":
                    case "副旬":
                    case "旬空":
                    case "天哭":
                    case "劫空":

                        if (siHua != null) {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }


                        break;

                    case "紫微":
                    case "天同":
                    case "天马":
                    case "天空":
                    case "天喜":
                    case "天寿":

                        if (siHua != null) {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + "旺");
                        }

                        break;

                    case "天机":
                    case "太阳":
                    case "武曲":
                    case "天府":
                    case "破军":
                    case "文昌":
                    case "文曲":

                        if (siHua != null) {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + "得" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + "得");
                        }

                        break;

                    case "太阴":

                        if (siHua != null) {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + "利" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + "利");
                        }
                        break;

                    case "贪狼":
                    case "孤辰":
                    case "龙池":
                    case "天德":
                    case "天伤":
                    case "左辅":

                        if (siHua != null) {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + "平" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + "平");
                        }

                        break;

                    case "解神":
                        if (siHua != null) {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + "不" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + "不");
                        }

                        break;

                    case "天梁":
                    case "陀罗":
                    case "火星":
                    case "铃星":
                    case "天贵":
                    case "天刑":
                    case "天姚":

                        if (siHua != null) {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.SHEN, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }
                        break;

                    default:
                        resultMap.put(PsaCons.SHEN, str);
                        break;
                }
            });
        }


    }

    /**
     * 酉宫庙旺...
     */
    protected static void splicingYouMiaoWang(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                // 拼接四化
                String siHua = doStrGetStarSiHua(str);
                // 分割四化星名
                str = doStrGetStarName(str);

                switch (str) {

                    case "文昌":
                    case "巨门":
                    case "文曲":
                    case "禄存":
                    case "天钺":
                    case "龙池":
                    case "截空":
                    case "三台":
                    case "天姚":
                    case "凤阁":
                    case "天刑":
                    case "旬空":
                    case "副旬":
                    case "天喜":
                    case "天福":
                    case "副截":

                        if (StringUtils.isNotBlank(siHua)) {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }


                        break;

                    case "紫微":
                    case "天机":
                    case "天府":
                    case "太阴":
                    case "七杀":
                    case "红鸾":
                    case "年解":
                    case "天才":

                        if (StringUtils.isNotBlank(siHua)) {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + "旺");
                        }
                        break;

                    case "天梁":
                    case "火星":
                    case "铃星":

                        if (StringUtils.isNotBlank(siHua)) {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + "得" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + "得");
                        }

                        break;

                    case "武曲":
                    case "贪狼":
                        if (StringUtils.isNotBlank(siHua)) {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + "利" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + "利");
                        }

                        break;

                    case "天哭":
                    case "天德":
                    case "地劫":
                        if (StringUtils.isNotBlank(siHua)) {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + "不" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + "不");
                        }

                        break;

                    case "太阳":
                    case "天同":
                    case "廉贞":
                    case "天官":
                    case "破碎":
                    case "天寿":
                    case "天伤":
                    case "咸池":

                        if (StringUtils.isNotBlank(siHua)) {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + "平" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + "平");
                        }

                        break;

                    case "天相":
                    case "破军":
                    case "擎羊":
                    case "右弼":
                    case "左辅":

                        if (StringUtils.isNotBlank(siHua)) {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }

                        break;

                    default:
                        if (StringUtils.isNotBlank(siHua)) {
                            resultMap.put(PsaCons.YOU, str + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.YOU, str);
                        }
                        break;
                }
            });
        }


    }

    /**
     * 戌宫庙旺...
     */
    protected static void splicingXuMiaoWang(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                String siHua = doStrGetStarSiHua(str);
                str = doStrGetStarName(str);

                switch (str) {
                    case "武曲":
                    case "天府":
                    case "贪狼":
                    case "天梁":
                    case "七杀":
                    case "擎羊":
                    case "陀罗":
                    case "火星":
                    case "铃星":
                    case "天刑":
                    case "右弼":
                    case "解神":
                    case "凤阁":
                    case "年解":
                    case "左辅":

                        if (siHua != null) {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }


                        break;

                    case "太阴":
                    case "破军":
                    case "天贵":
                    case "三台":

                        if (siHua != null) {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + "旺");
                        }

                        break;

                    case "紫微":
                    case "天相":

                        if (siHua != null) {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + "得" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + "得");
                        }
                        break;

                    case "天机":
                    case "廉贞":

                        if (siHua != null) {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + "利" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + "利");
                        }

                        break;

                    case "天同":
                    case "地劫":
                    case "八座":
                    case "华盖":
                    case "天官":
                    case "天伤":

                        if (siHua != null) {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + "平" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + "平");
                        }

                        break;

                    case "太阳":

                        if (siHua != null) {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + "不" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + "不");
                        }

                        break;

                    case "巨门":
                    case "文曲":
                    case "文昌":
                    case "龙池":
                    case "红鸾":
                    case "天虚":
                    case "旬空":
                    case "副旬":
                    case "寡宿":
                    case "天喜":
                    case "天使":
                    case "天才":
                    case "天空":

                        if (siHua != null) {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.XU, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }

                        break;

                    default:
                        resultMap.put(PsaCons.XU, str);
                        break;

                }
            });
        }


    }

    /**
     * 亥宫庙旺...
     */
    protected static void splicingHaiMiaoWang(MultiValueMap<String, String> resultMap, List<String> doList) {

        if (CollectionUtil.isNotEmpty(doList)) {

            doList.forEach(str -> {

                String siHua = doStrGetStarSiHua(str);
                str = doStrGetStarName(str);

                switch (str) {
                    case "天同":
                    case "太阴":
                    case "禄存":
                    case "红鸾":
                    case "天才":
                    case "大耗":

                        if (siHua != null) {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MAX);
                        }

                        break;

                    case "紫微":
                    case "巨门":
                    case "文曲":
                    case "天魁":
                    case "龙池":
                    case "天寿":
                    case "天使":
                    case "凤阁":
                    case "天官":
                    case "天伤":
                    case "天喜":

                        if (siHua != null) {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + "旺" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + "旺");
                        }

                        break;

                    case "天府":
                    case "天相":
                    case "年解":

                        if (siHua != null) {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + "得" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + "得");
                        }

                        break;

                    case "文昌":
                    case "火星":
                    case "铃星":
                        if (siHua != null) {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + "利" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + "利");
                        }
                        break;

                    case "天机":
                    case "武曲":
                    case "七杀":
                    case "破军":
                    case "天马":
                    case "三台":
                    case "天哭":
                    case "旬空":
                    case "右弼":
                    case "天空":
                    case "左辅":
                        if (siHua != null) {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + "平" + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + "平");
                        }
                        break;

                    case "太阳":
                    case "廉贞":
                    case "贪狼":
                    case "天梁":
                    case "陀罗":
                    case "天姚":
                    case "孤辰":

                        if (siHua != null) {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN + SPACE_SPLIT + siHua);
                        } else {
                            resultMap.put(PsaCons.HAI, str + SPACE_SPLIT + PsaCons.STAR_LIGHT_MIN);
                        }

                        break;

                    default:
                        resultMap.put(PsaCons.HAI, str);
                        break;
                }
            });
        }
    }

    /**
     * 大限
     */
    public static Map<String, Object> arrangeMaximumLimit(PsaResVo arrangeVo) {

        StartMaximumLimit daXian = arrangeVo.get起大限();

        Map<String, Object> daXianMap = new HashMap<>();

        daXianMap.put(arrangeVo.get命宫(), daXian.get命宫());
        daXianMap.put(arrangeVo.get事业(), daXian.get事业());
        daXianMap.put(arrangeVo.get兄弟(), daXian.get兄弟());
        daXianMap.put(arrangeVo.get夫妻(), daXian.get夫妻());
        daXianMap.put(arrangeVo.get交友(), daXian.get交友());
        daXianMap.put(arrangeVo.get父母(), daXian.get父母());
        daXianMap.put(arrangeVo.get田宅(), daXian.get田宅());
        daXianMap.put(arrangeVo.get疾厄(), daXian.get疾厄());
        daXianMap.put(arrangeVo.get福德(), daXian.get福德());
        daXianMap.put(arrangeVo.get子女(), daXian.get子女());
        daXianMap.put(arrangeVo.get财帛(), daXian.get财帛());
        daXianMap.put(arrangeVo.get迁移(), daXian.get迁移());

        return daXianMap;
    }

    /**
     * 天使天伤表
     * <p>
     * 天伤落交友宫、天使落疾厄宫（固定宫，与命宫无关）；
     * 交友宫 = 命宫逆数第 8 宫、疾厄宫 = 命宫逆数第 6 宫，
     * 按 12 地支序即 交友 = 命宫 + 5、疾厄 = 命宫 + 7（模 12）。
     */
    public static Map<String, String> getTianShiTianShangTable(String mingGong) {

        Map<String, String> map = new HashMap<>();

        switch (mingGong) {
            case PsaCons.ZI:
                map.put(PsaCons.SI, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.WEI, PsaCons.ANGEL_STAR);

                break;
            case PsaCons.CHOU:
                map.put(PsaCons.WU, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.SHEN, PsaCons.ANGEL_STAR);

                break;
            case PsaCons.YIN:

                map.put(PsaCons.WEI, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.YOU, PsaCons.ANGEL_STAR);

                break;
            case PsaCons.MAO:
                map.put(PsaCons.SHEN, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.XU, PsaCons.ANGEL_STAR);

                break;
            case PsaCons.CHEN:
                map.put(PsaCons.YOU, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.HAI, PsaCons.ANGEL_STAR);
                break;
            case PsaCons.SI:
                map.put(PsaCons.XU, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.ZI, PsaCons.ANGEL_STAR);

                break;
            case PsaCons.WU:
                map.put(PsaCons.HAI, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.CHOU, PsaCons.ANGEL_STAR);

                break;
            case PsaCons.WEI:
                map.put(PsaCons.ZI, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.YIN, PsaCons.ANGEL_STAR);

                break;
            case PsaCons.SHEN:
                map.put(PsaCons.CHOU, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.MAO, PsaCons.ANGEL_STAR);

                break;
            case PsaCons.YOU:
                map.put(PsaCons.YIN, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.CHEN, PsaCons.ANGEL_STAR);

                break;
            case PsaCons.XU:
                map.put(PsaCons.MAO, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.SI, PsaCons.ANGEL_STAR);

                break;
            case PsaCons.HAI:
                map.put(PsaCons.CHEN, PsaCons.TIAN_SHANG_STAR);
                map.put(PsaCons.WU, PsaCons.ANGEL_STAR);
                break;
        }
        return map;
    }

    /**
     * 流年将前诸星
     */
    public static Map<String, String> getLiuNianJiangQianTable(String nianE) {

        Map<String, String> map = new HashMap<>();

        // 寅午戌
        switch (nianE) {
            case "寅":
            case "午":
            case "戌":

                map.put("午", "将星");
                map.put("未", "攀鞍");
                map.put("申", "岁驿");
                map.put("酉", "息神");
                map.put("戌", "华盖");
                map.put("亥", "劫煞");
                map.put("子", "灾煞");
                map.put("丑", "天煞");
                map.put("寅", "指背");
                map.put("卯", "咸池");
                map.put("辰", "月煞");
                map.put("巳", "亡神");
                break;
            case "申":
            case "子":
            case "辰":

                map.put("子", "将星");
                map.put("丑", "攀鞍");
                map.put("寅", "岁驿");
                map.put("卯", "息神");
                map.put("辰", "华盖");
                map.put("巳", "劫煞");
                map.put("午", "灾煞");
                map.put("未", "天煞");
                map.put("申", "指背");
                map.put("酉", "咸池");
                map.put("戌", "月煞");
                map.put("亥", "亡神");
                break;
            case "巳":
            case "酉":
            case "丑":

                map.put("酉", "将星");
                map.put("戌", "攀鞍");
                map.put("亥", "岁驿");
                map.put("子", "息神");
                map.put("丑", "华盖");
                map.put("寅", "劫煞");
                map.put("卯", "灾煞");
                map.put("辰", "天煞");
                map.put("巳", "指背");
                map.put("午", "咸池");
                map.put("未", "月煞");
                map.put("申", "亡神");
                break;
            case "亥":
            case "卯":
            case "未":

                map.put("卯", "将星");
                map.put("辰", "攀鞍");
                map.put("巳", "岁驿");
                map.put("午", "息神");
                map.put("未", "华盖");
                map.put("申", "劫煞");
                map.put("酉", "灾煞");
                map.put("戌", "天煞");
                map.put("亥", "指背");
                map.put("子", "咸池");
                map.put("丑", "月煞");
                map.put("寅", "亡神");
                break;
        }

        return map;
    }

    /**
     * 流年岁前表
     */
    public static Map<String, String> getLiuNianSuiQianTable(String yearE) {
        Map<String, String> map = new HashMap<>();

        // 寅午戌
        switch (yearE) {
            case PsaCons.ZI:

                map.put("子", "岁建");
                map.put("丑", "晦气");
                map.put("寅", "丧门");
                map.put("卯", "贯索");
                map.put("辰", "官符");
                map.put("巳", "小耗");
                map.put("午", "大耗");
                map.put("未", "龙德");
                map.put("申", "白虎");
                map.put("酉", "天德");
                map.put("戌", "吊客");
                map.put("亥", "病符");
                break;

            case PsaCons.CHOU:
                map.put("丑", "岁建");
                map.put("寅", "晦气");
                map.put("卯", "丧门");
                map.put("辰", "贯索");
                map.put("巳", "官符");
                map.put("午", "小耗");
                map.put("未", "大耗");
                map.put("申", "龙德");
                map.put("酉", "白虎");
                map.put("戌", "天德");
                map.put("亥", "吊客");
                map.put("子", "病符");
                break;

            case PsaCons.YIN:
                map.put("寅", "岁建");
                map.put("卯", "晦气");
                map.put("辰", "丧门");
                map.put("巳", "贯索");
                map.put("午", "官符");
                map.put("未", "小耗");
                map.put("申", "大耗");
                map.put("酉", "龙德");
                map.put("戌", "白虎");
                map.put("亥", "天德");
                map.put("子", "吊客");
                map.put("丑", "病符");
                break;
            case PsaCons.MAO:
                map.put("卯", "岁建");
                map.put("辰", "晦气");
                map.put("巳", "丧门");
                map.put("午", "贯索");
                map.put("未", "官符");
                map.put("申", "小耗");
                map.put("酉", "大耗");
                map.put("戌", "龙德");
                map.put("亥", "白虎");
                map.put("子", "天德");
                map.put("丑", "吊客");
                map.put("寅", "病符");
                break;
            case PsaCons.CHEN:
                map.put("辰", "岁建");
                map.put("巳", "晦气");
                map.put("午", "丧门");
                map.put("未", "贯索");
                map.put("申", "官符");
                map.put("酉", "小耗");
                map.put("戌", "大耗");
                map.put("亥", "龙德");
                map.put("子", "白虎");
                map.put("丑", "天德");
                map.put("寅", "吊客");
                map.put("卯", "病符");

                break;
            case PsaCons.SI:
                map.put("巳", "岁建");
                map.put("午", "晦气");
                map.put("未", "丧门");
                map.put("申", "贯索");
                map.put("酉", "官符");
                map.put("戌", "小耗");
                map.put("亥", "大耗");
                map.put("子", "龙德");
                map.put("丑", "白虎");
                map.put("寅", "天德");
                map.put("卯", "吊客");
                map.put("辰", "病符");

                break;
            case PsaCons.WU:

                map.put("午", "岁建");
                map.put("未", "晦气");
                map.put("申", "丧门");
                map.put("酉", "贯索");
                map.put("戌", "官符");
                map.put("亥", "小耗");
                map.put("子", "大耗");
                map.put("丑", "龙德");
                map.put("寅", "白虎");
                map.put("卯", "天德");
                map.put("辰", "吊客");
                map.put("巳", "病符");

                break;
            case PsaCons.WEI:

                map.put("未", "岁建");
                map.put("申", "晦气");
                map.put("酉", "丧门");
                map.put("戌", "贯索");
                map.put("亥", "官符");
                map.put("子", "小耗");
                map.put("丑", "大耗");
                map.put("寅", "龙德");
                map.put("卯", "白虎");
                map.put("辰", "天德");
                map.put("巳", "吊客");
                map.put("午", "病符");

                break;
            case PsaCons.SHEN:

                map.put("申", "岁建");
                map.put("酉", "晦气");
                map.put("戌", "丧门");
                map.put("亥", "贯索");
                map.put("子", "官符");
                map.put("丑", "小耗");
                map.put("寅", "大耗");
                map.put("卯", "龙德");
                map.put("辰", "白虎");
                map.put("巳", "天德");
                map.put("午", "吊客");
                map.put("未", "病符");

                break;
            case PsaCons.YOU:

                map.put("酉", "岁建");
                map.put("戌", "晦气");
                map.put("亥", "丧门");
                map.put("子", "贯索");
                map.put("丑", "官符");
                map.put("寅", "小耗");
                map.put("卯", "大耗");
                map.put("辰", "龙德");
                map.put("巳", "白虎");
                map.put("午", "天德");
                map.put("未", "吊客");
                map.put("申", "病符");

                break;
            case PsaCons.XU:

                map.put("戌", "岁建");
                map.put("亥", "晦气");
                map.put("子", "丧门");
                map.put("丑", "贯索");
                map.put("寅", "官符");
                map.put("卯", "小耗");
                map.put("辰", "大耗");
                map.put("巳", "龙德");
                map.put("午", "白虎");
                map.put("未", "天德");
                map.put("申", "吊客");
                map.put("酉", "病符");

                break;
            case PsaCons.HAI:

                map.put("亥", "岁建");
                map.put("子", "晦气");
                map.put("丑", "丧门");
                map.put("寅", "贯索");
                map.put("卯", "官符");
                map.put("辰", "小耗");
                map.put("巳", "大耗");
                map.put("午", "龙德");
                map.put("未", "白虎");
                map.put("申", "天德");
                map.put("酉", "吊客");
                map.put("戌", "病符");
                break;
        }

        return map;

    }

    /**
     * 十二长生序（长生起，顺行排列）
     */
    private static final String[] CHANG_SHENG_12 =
            {"长生", "沐浴", "冠带", "临官", "帝旺", "衰", "病", "死", "墓", "绝", "胎", "养"};

    /**
     * 十二长生星表
     *
     * <p>按五行局定长生起点：水二局 / 土五局起申、木三局起亥、金四局起巳、火六局起寅；
     * 再由阴阳定行向：阳男阴女顺行、阴男阳女逆行（与 {@link #getBoShi12Stars} 行向口径一致）。</p>
     *
     * @param wuXingJu 五行局（水二局/木三局/金四局/土五局/火六局）
     * @param yy       阴阳（阳男/阴女 顺行，阴男/阳女 逆行）
     * @return 地支 → 十二长生星名；五行局无法识别时返回空 Map
     */
    public static Map<String, String> get12ChangShengTable(String wuXingJu, String yy) {

        Map<String, String> map = new HashMap<>();

        /* 长生起点 */
        String changShengStart;
        switch (wuXingJu) {
            case "水二局":
            case "土五局":
                changShengStart = PsaCons.SHEN;
                break;
            case "木三局":
                changShengStart = PsaCons.HAI;
                break;
            case "金四局":
                changShengStart = PsaCons.SI;
                break;
            case "火六局":
                changShengStart = PsaCons.YIN;
                break;
            default:
                return map;
        }

        boolean forward = yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE);
        int startIdx = branchIndex(changShengStart);
        if (startIdx < 0) {
            return map;
        }

        for (int i = 0; i < BRANCHES.length; i++) {
            int starIdx = forward ? i : (BRANCHES.length - i) % BRANCHES.length;
            map.put(BRANCHES[(startIdx + i) % BRANCHES.length], CHANG_SHENG_12[starIdx]);
        }

        return map;
    }

    /**
     * 安生博士12星
     */
    public static Map<String, String> getBoShi12Stars(String luCun, String yy) {

        Map<String, String> map = new HashMap<>();

        switch (luCun) {
            case "子":

                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {

                    map.put("子", "博士");
                    map.put("丑", "力士");
                    map.put("寅", "青龙");
                    map.put("卯", "小耗");
                    map.put("辰", "将军");
                    map.put("巳", "奏书");
                    map.put("午", "飞廉");
                    map.put("未", "喜神");
                    map.put("申", "病符");
                    map.put("酉", "大耗");
                    map.put("戌", "伏兵");
                    map.put("亥", "官府");
                } else {

                    map.put("子", "博士");
                    map.put("丑", "官府");
                    map.put("寅", "伏兵");
                    map.put("卯", "大耗");
                    map.put("辰", "病符");
                    map.put("巳", "喜神");
                    map.put("午", "飞廉");
                    map.put("未", "奏书");
                    map.put("申", "将军");
                    map.put("酉", "小耗");
                    map.put("戌", "青龙");
                    map.put("亥", "力士");
                }
                break;

            case "丑":
                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {
                    map.put("丑", "博士");
                    map.put("寅", "力士");
                    map.put("卯", "青龙");
                    map.put("辰", "小耗");
                    map.put("巳", "将军");
                    map.put("午", "奏书");
                    map.put("未", "飞廉");
                    map.put("申", "喜神");
                    map.put("酉", "病符");
                    map.put("戌", "大耗");
                    map.put("亥", "伏兵");
                    map.put("子", "官府");
                } else {

                    map.put("丑", "博士");
                    map.put("寅", "官府");
                    map.put("卯", "伏兵");
                    map.put("辰", "大耗");
                    map.put("巳", "病符");
                    map.put("午", "喜神");
                    map.put("未", "飞廉");
                    map.put("申", "奏书");
                    map.put("酉", "将军");
                    map.put("戌", "小耗");
                    map.put("亥", "青龙");
                    map.put("子", "力士");
                }
                break;
            case PsaCons.YIN:
                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {
                    map.put("寅", "博士");
                    map.put("卯", "力士");
                    map.put("辰", "青龙");
                    map.put("巳", "小耗");
                    map.put("午", "将军");
                    map.put("未", "奏书");
                    map.put("申", "飞廉");
                    map.put("酉", "喜神");
                    map.put("戌", "病符");
                    map.put("亥", "大耗");
                    map.put("子", "伏兵");
                    map.put("丑", "官府");
                } else {
                    map.put("寅", "博士");
                    map.put("卯", "官府");
                    map.put("辰", "伏兵");
                    map.put("巳", "大耗");
                    map.put("午", "病符");
                    map.put("未", "喜神");
                    map.put("申", "飞廉");
                    map.put("酉", "奏书");
                    map.put("戌", "将军");
                    map.put("亥", "小耗");
                    map.put("子", "青龙");
                    map.put("丑", "力士");
                }
                break;
            case PsaCons.MAO:

                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {

                    map.put("卯", "博士");
                    map.put("辰", "力士");
                    map.put("巳", "青龙");
                    map.put("午", "小耗");
                    map.put("未", "将军");
                    map.put("申", "奏书");
                    map.put("酉", "飞廉");
                    map.put("戌", "喜神");
                    map.put("亥", "病符");
                    map.put("子", "大耗");
                    map.put("丑", "伏兵");
                    map.put("寅", "官府");
                } else {
                    map.put("卯", "博士");
                    map.put("辰", "官府");
                    map.put("巳", "伏兵");
                    map.put("午", "大耗");
                    map.put("未", "病符");
                    map.put("申", "喜神");
                    map.put("酉", "飞廉");
                    map.put("戌", "奏书");
                    map.put("亥", "将军");
                    map.put("子", "小耗");
                    map.put("丑", "青龙");
                    map.put("寅", "力士");
                }
                break;
            case PsaCons.CHEN:

                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {
                    map.put("辰", "博士");
                    map.put("巳", "力士");
                    map.put("午", "青龙");
                    map.put("未", "小耗");
                    map.put("申", "将军");
                    map.put("酉", "奏书");
                    map.put("戌", "飞廉");
                    map.put("亥", "喜神");
                    map.put("子", "病符");
                    map.put("丑", "大耗");
                    map.put("寅", "伏兵");
                    map.put("卯", "官府");
                } else {
                    map.put("辰", "博士");
                    map.put("巳", "官府");
                    map.put("午", "伏兵");
                    map.put("未", "大耗");
                    map.put("申", "病符");
                    map.put("酉", "喜神");
                    map.put("戌", "飞廉");
                    map.put("亥", "奏书");
                    map.put("子", "将军");
                    map.put("丑", "小耗");
                    map.put("寅", "青龙");
                    map.put("卯", "力士");
                }
                break;
            case PsaCons.SI:
                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {

                    map.put("巳", "博士");
                    map.put("午", "力士");
                    map.put("未", "青龙");
                    map.put("申", "小耗");
                    map.put("酉", "将军");
                    map.put("戌", "奏书");
                    map.put("亥", "飞廉");
                    map.put("子", "喜神");
                    map.put("丑", "病符");
                    map.put("寅", "大耗");
                    map.put("卯", "伏兵");
                    map.put("辰", "官府");
                } else {
                    map.put("巳", "博士");
                    map.put("午", "官府");
                    map.put("未", "伏兵");
                    map.put("申", "大耗");
                    map.put("酉", "病符");
                    map.put("戌", "喜神");
                    map.put("亥", "飞廉");
                    map.put("子", "奏书");
                    map.put("丑", "将军");
                    map.put("寅", "小耗");
                    map.put("卯", "青龙");
                    map.put("辰", "力士");
                }
                break;
            case PsaCons.WU:
                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {
                    map.put("午", "博士");
                    map.put("未", "力士");
                    map.put("申", "青龙");
                    map.put("酉", "小耗");
                    map.put("戌", "将军");
                    map.put("亥", "奏书");
                    map.put("子", "飞廉");
                    map.put("丑", "喜神");
                    map.put("寅", "病符");
                    map.put("卯", "大耗");
                    map.put("辰", "伏兵");
                    map.put("巳", "官府");
                } else {
                    map.put("午", "博士");
                    map.put("未", "官府");
                    map.put("申", "伏兵");
                    map.put("酉", "大耗");
                    map.put("戌", "病符");
                    map.put("亥", "喜神");
                    map.put("子", "飞廉");
                    map.put("丑", "奏书");
                    map.put("寅", "将军");
                    map.put("卯", "小耗");
                    map.put("辰", "青龙");
                    map.put("巳", "力士");
                }
                break;
            case PsaCons.WEI:
                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {
                    map.put("未", "博士");
                    map.put("申", "力士");
                    map.put("酉", "青龙");
                    map.put("戌", "小耗");
                    map.put("亥", "将军");
                    map.put("子", "奏书");
                    map.put("丑", "飞廉");
                    map.put("寅", "喜神");
                    map.put("卯", "病符");
                    map.put("辰", "大耗");
                    map.put("巳", "伏兵");
                    map.put("午", "官府");
                } else {
                    map.put("未", "博士");
                    map.put("申", "官府");
                    map.put("酉", "伏兵");
                    map.put("戌", "大耗");
                    map.put("亥", "病符");
                    map.put("子", "喜神");
                    map.put("丑", "飞廉");
                    map.put("寅", "奏书");
                    map.put("卯", "将军");
                    map.put("辰", "小耗");
                    map.put("巳", "青龙");
                    map.put("午", "力士");
                }
                break;
            case PsaCons.SHEN:
                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {
                    map.put("申", "博士");
                    map.put("酉", "力士");
                    map.put("戌", "青龙");
                    map.put("亥", "小耗");
                    map.put("子", "将军");
                    map.put("丑", "奏书");
                    map.put("寅", "飞廉");
                    map.put("卯", "喜神");
                    map.put("辰", "病符");
                    map.put("巳", "大耗");
                    map.put("午", "伏兵");
                    map.put("未", "官府");
                } else {
                    map.put("申", "博士");
                    map.put("酉", "官府");
                    map.put("戌", "伏兵");
                    map.put("亥", "大耗");
                    map.put("子", "病符");
                    map.put("丑", "喜神");
                    map.put("寅", "飞廉");
                    map.put("卯", "奏书");
                    map.put("辰", "将军");
                    map.put("巳", "小耗");
                    map.put("午", "青龙");
                    map.put("未", "力士");
                }
                break;
            case PsaCons.YOU:
                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {
                    map.put("酉", "博士");
                    map.put("戌", "力士");
                    map.put("亥", "青龙");
                    map.put("子", "小耗");
                    map.put("丑", "将军");
                    map.put("寅", "奏书");
                    map.put("卯", "飞廉");
                    map.put("辰", "喜神");
                    map.put("巳", "病符");
                    map.put("午", "大耗");
                    map.put("未", "伏兵");
                    map.put("申", "官府");
                } else {
                    map.put("酉", "博士");
                    map.put("戌", "官府");
                    map.put("亥", "伏兵");
                    map.put("子", "大耗");
                    map.put("丑", "病符");
                    map.put("寅", "喜神");
                    map.put("卯", "飞廉");
                    map.put("辰", "奏书");
                    map.put("巳", "将军");
                    map.put("午", "小耗");
                    map.put("未", "青龙");
                    map.put("申", "力士");
                }
                break;
            case PsaCons.XU:
                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {
                    map.put("戌", "博士");
                    map.put("亥", "力士");
                    map.put("子", "青龙");
                    map.put("丑", "小耗");
                    map.put("寅", "将军");
                    map.put("卯", "奏书");
                    map.put("辰", "飞廉");
                    map.put("巳", "喜神");
                    map.put("午", "病符");
                    map.put("未", "大耗");
                    map.put("申", "伏兵");
                    map.put("酉", "官府");
                } else {
                    map.put("戌", "博士");
                    map.put("亥", "官府");
                    map.put("子", "伏兵");
                    map.put("丑", "大耗");
                    map.put("寅", "病符");
                    map.put("卯", "喜神");
                    map.put("辰", "飞廉");
                    map.put("巳", "奏书");
                    map.put("午", "将军");
                    map.put("未", "小耗");
                    map.put("申", "青龙");
                    map.put("酉", "力士");
                }
                break;
            case PsaCons.HAI:
                /* 顺行 */
                if (yy.equals(PsaCons.YANG_MALE) || yy.equals(PsaCons.YIN_FEMALE)) {
                    map.put("亥", "博士");
                    map.put("子", "力士");
                    map.put("丑", "青龙");
                    map.put("寅", "小耗");
                    map.put("卯", "将军");
                    map.put("辰", "奏书");
                    map.put("巳", "飞廉");
                    map.put("午", "喜神");
                    map.put("未", "病符");
                    map.put("申", "大耗");
                    map.put("酉", "伏兵");
                    map.put("戌", "官府");
                } else {
                    map.put("亥", "博士");
                    map.put("子", "官府");
                    map.put("丑", "伏兵");
                    map.put("寅", "大耗");
                    map.put("卯", "病符");
                    map.put("辰", "喜神");
                    map.put("巳", "飞廉");
                    map.put("午", "奏书");
                    map.put("未", "将军");
                    map.put("申", "小耗");
                    map.put("酉", "青龙");
                    map.put("戌", "力士");
                }
                break;
        }

        return map;
    }

    /**
     * 年支定生肖
     */
    public static String yearEToZodiac(String yearE) {

        switch (yearE) {

            case "子":
                return "鼠";
            case "丑":
                return "牛";
            case "寅":
                return "虎";
            case "卯":
                return "兔";
            case "辰":
                return "龙";
            case "巳":
                return "蛇";
            case "午":
                return "马";
            case "未":
                return "羊";
            case "申":
                return "猴";
            case "酉":
                return "鸡";
            case "戌":
                return "狗";
            case "亥":
                return "猪";
        }

        return PsaCons.NULL_STR;
    }

    }
