package com.mllmm.opensource.api.psa.service.impl;

import com.mllmm.opensource.api.psa.model.dto.PsaRequestDto;
import com.mllmm.opensource.api.psa.model.po.req.PsaRequestPo;
import com.mllmm.opensource.api.psa.model.vo.*;
import com.mllmm.opensource.api.psa.model.vo.response.*;
import com.mllmm.opensource.api.psa.service.*;
import com.mllmm.opensource.api.psa.utils.PsaCons;
import com.mllmm.opensource.api.psa.utils.PsaDataCal;
import com.mllmm.opensource.api.psa.utils.PsaUtils;
import com.mllmm.opensource.api.psa.utils.cal.Gua8Cal;
import com.mllmm.opensource.api.psa.solarTerm.model.SolarTermResponseVo;
import com.mllmm.opensource.api.psa.solarTerm.service.SolarTermStartPointService;
import com.mllmm.opensource.api.psa.solarTerm.utils.arrange.model.SolarTermLunarHEResult;
import com.mllmm.opensource.api.utils.GlobalCons;
import com.mllmm.opensource.api.utils.HEChangeUtils;
import com.mllmm.opensource.api.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.mllmm.opensource.api.psa.utils.PsaUtils.countFleetingTime;
import static com.mllmm.opensource.api.utils.StringUtils.doNullStr;


/**
 * 紫微斗数 八字命盘
 *
 * @author mango
 * {@code @date} 2023/12/19
 */
@Slf4j
@Service
public class PsaStartPointServiceImpl implements PsaStartPointService {

    /**
     * 紫微斗数基础数据查询
     */
    @Resource
    PsaDataService psaDataService;

    @Resource
    SolarTermStartPointService startPointService;

    /**
     * 排盘
     */
    @Override
    public Result<Object> arrange(PsaRequestDto param, HttpServletRequest servletRequest) throws Exception {

        long requestStartTime = System.currentTimeMillis();

        /* 转换请求参数 */
        PsaRequestPo paramsPo = PsaUtils.getParamsPo(param);

        /* 组装返回值 */
        PsaResVo responseVo = new PsaResVo();
        String arrangeDate = param.getArrangeDate();

        // 是否为闰月
        String leapMonth = paramsPo.getIsLeapMonth();
        responseVo.set闰月(leapMonth);

        /* 取生月 */
        String monthOfBirth = paramsPo.getMonthOfBirth();

        /* 排四柱 */
        arrangeFourPillars(responseVo, arrangeDate);

        /* 两个默认值 */
        responseVo.set天伤(PsaCons.JIAO_YOU);
        responseVo.set天使(PsaCons.JI_E);

        /* 获取用户基本信息 */
        String gender = paramsPo.getGender();
        // 生时
        String hourOfBirth = paramsPo.getTimeOfBirth();
        // 年干
        String yearH = paramsPo.getYearH();
        // 生时地支
        String hourE = paramsPo.getHourE();
        // 年支
        String yearE = paramsPo.getYearE();
        // 生日
        String dayOfBirth = paramsPo.getDayOfBirth();

        // 四星：三台八座、恩光天贵需另行计算后并入。
        // 注意：该集合原为类成员变量，而本类是 Spring 单例，多请求并发会互相覆盖星曜数据，
        // 属线程安全隐患；现改为每次请求独立的方法内局部变量。
        Map<String, String> countFourStars = new HashMap<>();

        // 生肖
        String zodiac = PsaDataCal.yearEToZodiac(yearE);
        responseVo.set生肖(zodiac);

        // 年支计算小流年
        Map<String, String> fleetingTimeMap = countFleetingTime(yearE);
        responseVo.set流年(fleetingTimeMap);

        /* 年支 */
        responseVo.set年支(yearE);

        /* 根据年支定身主星 */
        responseVo.set身主(PsaUtils.shenZhu(yearE));

        /* 根据年干定阴阳五行 */
        YearHVo tianGanVo = psaDataService.decideYinYang(yearH);
        setYinYang(responseVo, tianGanVo, gender);
        // 获取该用户为阴男阴女还是阳男阳女 {用于起大限}
        String sexAttribute = responseVo.get阴阳();

        /* 排先天卦后天卦 */
        arrangeGua64(responseVo, gender, sexAttribute, arrangeDate);

        /* 根据{时支}和{生月}定命宫身宫 */
        MingShenGongVo mingShenGongVo = psaDataService.decideMingShenGong(hourE, monthOfBirth);
        // 命宫
        String mingGong = mingShenGongVo.getMingGong();
        responseVo.set命宫(mingGong);
        // 身宫
        String shenGong = mingShenGongVo.getShenGong();
        responseVo.set身宫(shenGong);

        /* 根据{命宫}定命主 */
        responseVo.set命主(PsaUtils.mingZhu(mingGong));


        /* 根据命宫定十二宫所在地支 */
        Palace12Vo gong12Vo = psaDataService.decideGong12(mingGong);
        // 定十二宫
        sePalace12(responseVo, gong12Vo);

        /* 定十二宫天干表按{本生年干} */
        YearHPalace12Vo nianGanGong12Vo = psaDataService.decideGong12ByYearH(yearH);
        setGong12TianGan(responseVo, nianGanGong12Vo);

        /* 定五行局表按{本生年干及命宫} */
        FiveElementSetVo fiveElementSetVo = psaDataService.decideFiveElementSet(mingGong, yearH);
        String fiveElementSet = fiveElementSetVo.getFiveElementSet();
        responseVo.set五行局(fiveElementSet);

        /* 起紫微表按{命宫五行局及本生日} */
        DecideSPSVo decideSPSVo = psaDataService.decideSPS(fiveElementSet, dayOfBirth);
        String spsBelong = decideSPSVo.getEarthlyBranches();
        responseVo.set紫微星(spsBelong);

        /* 定紫微诸星 */
        SPSDecideStarsVo spsDecideStarsVo = psaDataService.spsDecideStars(spsBelong);
        // 天府星
        String tianFuXing = spsDecideStarsVo.getTianFu();
        setSPSStars(responseVo, spsDecideStarsVo);

        /* 定天府诸星 */
        TianFuStarsVo tianFuStarsVo = psaDataService.determineTianFuStars(tianFuXing);
        setTianFuDecideStars(responseVo, tianFuStarsVo);

        /* 生时定诸位星 */
        HourOfBirthStarsVo hourOfBirthStarsVo = psaDataService.decideHourOfBirthStars(hourE, yearE);
        setHourOfBirthStars(responseVo, hourOfBirthStarsVo);

        // 定文昌文曲工位用于计算恩光天贵
        String wenQuIndex = hourOfBirthStarsVo.getWenQu();
        String wenChangIndex = hourOfBirthStarsVo.getWenChang();
        Map<String, String> mapEnGuangTianGui = PsaUtils.calculateEnGuangTianGui(wenChangIndex, wenQuIndex, Integer.parseInt(dayOfBirth));
        countFourStars.putAll(mapEnGuangTianGui);

        /* 生月定诸星 */
        MonthOfBirthStarsVo monthOfBirthStarsVo = psaDataService.decideMonthOfBirthStars(monthOfBirth);
        setMonthOfBirthStars(responseVo, monthOfBirthStarsVo, monthOfBirth);

        // 定左辅右弼所在宫位用于计算三台八座
        String zuoFuIndex = monthOfBirthStarsVo.getZuoFu();
        String youBiIndex = monthOfBirthStarsVo.getYouBi();

        Map<String, String> mapSanTaiBaZuo = PsaUtils.calculateSanTaiBaZuo(zuoFuIndex, youBiIndex, Integer.parseInt(dayOfBirth));

        countFourStars.putAll(mapSanTaiBaZuo);

        // 设置进去
        responseVo.setCountFourStars(countFourStars);

        /* 年干定诸星 */
        YearHStarsVo yearHStarsVo = psaDataService.decideYearHStars(yearH);
        setYearHStars(responseVo, yearHStarsVo);

        /* 年支定诸星 */
        YearEStarsVo nianZhiStarsVo = psaDataService.decideYearEStars(yearE);
        setYearEStars(responseVo, nianZhiStarsVo);

        /* 起大限根据{五行局}{阴男阴女，阳男阳女} */
        StartMaximumLimitVo startMaximumLimitVo = psaDataService.startMaximumLimit(fiveElementSet, sexAttribute);
        setMaximumLimit(responseVo, startMaximumLimitVo);

        /* 起小限按{年支}{性别} */
        List<StartSmallLimitVo> qiXiaoXianPos = psaDataService.startSmallLimit(yearE, gender);
        setSmallLimit(responseVo, qiXiaoXianPos);

        /* 奇门信息 */
        SolarTermResponseVo arrangeQmVo = new SolarTermResponseVo();
        try {
            arrangeQmVo = startPointService.arrange(arrangeDate, gender);

        } catch (Exception e) {

            log.error("排列奇门遁甲信息失败...");
        }

        /* 组装返回值 */
        PsaPalace12ResVo mainVo12GongRes = assembleResponseData(responseVo, arrangeQmVo);

        log.info("紫微斗数排盘结果::{}", mainVo12GongRes);

        /* 保存请求日志 */
        return Result.ok(mainVo12GongRes, GlobalCons.QUERY_SUCCESS);
    }


    private void arrangeGua64(PsaResVo responseVo, String gender, String sexAttribute, String arrangeDate) {

        String 四柱年 = responseVo.get四柱年();

        String 四柱月 = responseVo.get四柱月();

        String 四柱日 = responseVo.get四柱日();

        String 四柱时 = responseVo.get四柱时();

        Integer yearDigit = Integer.parseInt(arrangeDate.substring(0, 4));

        Map<String, String> map = Gua8Cal.calDigitByHE(四柱年, 四柱月, 四柱日, 四柱时, yearDigit, gender, sexAttribute);

        // 先天卦
        String innateGua64 = map.get(Gua8Cal.INNATE_GUA_64);

        // 后天卦
        String postnatalGua64 = map.get(Gua8Cal.POSTNATAL_GUA_64);

        responseVo.set先天卦(innateGua64);
        responseVo.set后天卦(postnatalGua64);
    }


    /**
     * 排四柱
     */
    private void arrangeFourPillars(PsaResVo responseVo, String date) throws Exception {

        SolarTermLunarHEResult qmLunarHEResult = HEChangeUtils.generateHE(date);

        // 农历年月日
        String lunarDateSplitJointResult = qmLunarHEResult.getLunarDate();
        responseVo.set农历日期(lunarDateSplitJointResult);

        // 年干支
        String yearHE = qmLunarHEResult.getYearHE();
        responseVo.set四柱年(yearHE);

        // 月干支
        String monthHE = qmLunarHEResult.getMonthHE();
        responseVo.set四柱月(monthHE);

        // 日干支
        String dayHE = qmLunarHEResult.getDayHE();
        responseVo.set四柱日(dayHE);

        // 时干支
        String hourHE = qmLunarHEResult.getHourHE();
        responseVo.set四柱时(hourHE);

        // 生肖
        String zodiac = qmLunarHEResult.getZodiac();
        // responseVo.set生肖(zodiac);
    }

    /**
     * 组装返回值
     * <p>
     * 十二宫的宫名 / 星曜 / 大限 / 小限改为一次性构建上下文（见 PsaDataCal.GongContext），
     * 逐宫只做取值与装配；随宫的五张星表（流年、十二长生、将前、岁前、博士）按地支循环写入。
     */
    private PsaPalace12ResVo assembleResponseData(PsaResVo responseVo, SolarTermResponseVo arrangeQmVo) {

        PsaPalace12ResVo res = new PsaPalace12ResVo();

        /* 随盘奇门信息：节气大运表 / 起运时间 */
        if (arrangeQmVo != null) {
            if (arrangeQmVo.get节气大运表() != null) {
                res.set节气大运表(arrangeQmVo.get节气大运表());
            }
            if (arrangeQmVo.get起运时间() != null) {
                res.set起运时间(arrangeQmVo.get起运时间());
            }
        }

        /* 顶层基础信息 */
        res.set闰月(responseVo.get闰月());
        res.set命宫(responseVo.get命宫());
        res.set身宫(responseVo.get身宫());
        res.set五行局(doNullStr(responseVo.get五行局()));
        res.set紫微星(doNullStr(responseVo.get紫微星()));
        res.set命主(doNullStr(responseVo.get命主()));
        res.set身主(doNullStr(responseVo.get身主()));
        res.set阴阳(doNullStr(responseVo.get阴阳()));
        res.set天伤(doNullStr(responseVo.get天伤()));
        res.set天使(doNullStr(responseVo.get天使()));
        res.set先天卦(doNullStr(responseVo.get先天卦()));
        res.set后天卦(doNullStr(responseVo.get后天卦()));
        res.set生肖(responseVo.get生肖());

        /* 四柱与农历 */
        res.set四柱年(responseVo.get四柱年());
        res.set四柱月(responseVo.get四柱月());
        res.set四柱日(responseVo.get四柱日());
        res.set四柱时(responseVo.get四柱时());
        res.set农历日期(responseVo.get农历日期());

        /* 年干定诸星：四化 + 禄存 */
        YearHStars nianGanStars = responseVo.get年干定诸星();
        String huaJi = doNullStr(nianGanStars.get化忌());
        String huaQuan = doNullStr(nianGanStars.get化权());
        String huaLu = doNullStr(nianGanStars.get化禄());
        String huaKe = doNullStr(nianGanStars.get化科());
        res.set化忌(huaJi);
        res.set化权(huaQuan);
        res.set化禄(huaLu);
        res.set化科(huaKe);

        /* 紫微星若带四化，需拼接在紫微星名之后 */
        String purpleStar = responseVo.get紫微星();
        String siHuaInPurpleStar = null;
        if (huaJi.equals(PsaCons.PURPLE_STAR)) {
            siHuaInPurpleStar = PsaCons.HUA_JI;
        } else if (huaQuan.equals(PsaCons.PURPLE_STAR)) {
            siHuaInPurpleStar = PsaCons.HUA_QUAN;
        } else if (huaLu.equals(PsaCons.PURPLE_STAR)) {
            siHuaInPurpleStar = PsaCons.HUA_LU;
        } else if (huaKe.equals(PsaCons.PURPLE_STAR)) {
            siHuaInPurpleStar = PsaCons.HUA_KE;
        }

        /* 天使天伤表（天伤固定落交友、天使固定落疾厄） */
        res.set天使天伤表(PsaDataCal.getTianShiTianShangTable(responseVo.get命宫()));

        /* 十二宫共享上下文（宫名 / 星曜 / 大限 / 小限只计算一次） */
        Map<String, String> countFourStars = responseVo.getCountFourStars();
        PsaDataCal.GongContext gongContext = PsaDataCal.buildGongContext(responseVo, purpleStar, siHuaInPurpleStar, countFourStars);

        /* 随宫的五张星表 */
        Map<String, String> boShi12Stars = PsaDataCal.getBoShi12Stars(nianGanStars.get禄存(), responseVo.get阴阳());
        Map<String, String> liuNianSuiQianTable = PsaDataCal.getLiuNianSuiQianTable(responseVo.get年支());
        Map<String, String> liuNianJiangQianTable = PsaDataCal.getLiuNianJiangQianTable(responseVo.get年支());
        Map<String, String> changSheng12Table = PsaDataCal.get12ChangShengTable(responseVo.get五行局(), responseVo.get阴阳());
        Map<String, String> fleetingTime = responseVo.get流年();

        /* 逐宫组装 */
        for (String branch : PsaDataCal.BRANCHES) {
            GongRes gong = PsaDataCal.getGongData(gongContext, branch);
            gong.set流年(fleetingTime.get(branch));
            gong.set十二长生星(changSheng12Table.get(branch));
            gong.set流年将前星(liuNianJiangQianTable.get(branch));
            gong.set流年岁前星(liuNianSuiQianTable.get(branch));
            gong.set十二博士星(boShi12Stars.get(branch));
            setGong(res, branch, gong);
        }

        return res;
    }

    /**
     * 按地支把单宫写入返回值（地支 → 字段一一对应）
     */
    private void setGong(PsaPalace12ResVo res, String branch, GongRes gong) {
        switch (branch) {
            case PsaCons.ZI:
                res.set子(gong);
                break;
            case PsaCons.CHOU:
                res.set丑(gong);
                break;
            case PsaCons.YIN:
                res.set寅(gong);
                break;
            case PsaCons.MAO:
                res.set卯(gong);
                break;
            case PsaCons.CHEN:
                res.set辰(gong);
                break;
            case PsaCons.SI:
                res.set巳(gong);
                break;
            case PsaCons.WU:
                res.set午(gong);
                break;
            case PsaCons.WEI:
                res.set未(gong);
                break;
            case PsaCons.SHEN:
                res.set申(gong);
                break;
            case PsaCons.YOU:
                res.set酉(gong);
                break;
            case PsaCons.XU:
                res.set戌(gong);
                break;
            case PsaCons.HAI:
                res.set亥(gong);
                break;
            default:
                break;
        }
    }

    /**
     * 起小限
     */

    private void setSmallLimit(PsaResVo responseVo, List<StartSmallLimitVo> vos) {

        StartSmallLimit startSmallLimit = new StartSmallLimit();
        startSmallLimit.setVos(vos);

        responseVo.set起小限(startSmallLimit);
    }


    /**
     * 起大限
     */
    private void setMaximumLimit(PsaResVo responseVo, StartMaximumLimitVo vo) {

        StartMaximumLimit startMaximumLimit = new StartMaximumLimit();

        // 命宫
        String mingGong = vo.getMingGong();
        startMaximumLimit.set命宫(doNullStr(mingGong));

        // 兄弟宫
        String xiongDi = vo.getXiongDi();
        startMaximumLimit.set兄弟(doNullStr(xiongDi));

        // 夫妻宫
        String fuQi = vo.getFuQi();
        startMaximumLimit.set夫妻(doNullStr(fuQi));

        // 子女宫
        String ziNv = vo.getZiNv();
        startMaximumLimit.set子女(doNullStr(ziNv));

        // 财帛宫
        String caiBo = vo.getCaiBo();
        startMaximumLimit.set财帛(doNullStr(caiBo));

        // 疾厄宫
        String jie = vo.getJie();
        startMaximumLimit.set疾厄(doNullStr(jie));

        // 迁移宫
        String qianYi = vo.getQianYi();
        startMaximumLimit.set迁移(doNullStr(qianYi));

        // 奴仆宫
        String nuPu = vo.getNuPu();
        startMaximumLimit.set交友(doNullStr(nuPu));

        // 事业宫
        String shiYe = vo.getShiYe();
        startMaximumLimit.set事业(doNullStr(shiYe));

        // 田宅宫
        String tianZhai = vo.getTianZhai();
        startMaximumLimit.set田宅(doNullStr(tianZhai));

        // 福德宫
        String fuDe = vo.getFuDe();
        startMaximumLimit.set福德(doNullStr(fuDe));

        // 父母宫
        String fuMu = vo.getFuMu();
        startMaximumLimit.set父母(doNullStr(fuMu));

        responseVo.set起大限(startMaximumLimit);
    }

    /**
     * 阴阳五行
     */
    private void setYinYang(PsaResVo responseVo, YearHVo yearHVo, String sex) {

        responseVo.set阴阳(PsaUtils.changeYinYang(yearHVo.getYinYang()) + sex);

        responseVo.set五行(yearHVo.getFiveElement());
    }

    /**
     * 年支定诸星
     */
    private void setYearEStars(PsaResVo responseVo, YearEStarsVo vo) {

        YearEStars yearEStars = new YearEStars();

        String tianMa = vo.getTianMa();
        yearEStars.set天马(doNullStr(tianMa));

        String jieShen = vo.getJieShen();
        yearEStars.set年解(doNullStr(jieShen));

        String tianKu = vo.getTianKu();
        yearEStars.set天哭(doNullStr(tianKu));

        String tianXu = vo.getTianXu();
        yearEStars.set天虚(doNullStr(tianXu));

        String longChi = vo.getLongChi();
        yearEStars.set龙池(doNullStr(longChi));

        String fengGe = vo.getFengGe();
        yearEStars.set凤阁(doNullStr(fengGe));

        String hongLuan = vo.getHongLuan();
        yearEStars.set红鸾(hongLuan);

        String tianXi = vo.getTianXi();
        yearEStars.set天喜(doNullStr(tianXi));

        String guChen = vo.getGuChen();
        yearEStars.set孤辰(doNullStr(guChen));

        String guaSu = vo.getGuaSu();
        yearEStars.set寡宿(doNullStr(guaSu));

        String feiLian = vo.getFeiLian();
        yearEStars.set蜚廉(doNullStr(feiLian));

        String poSui = vo.getPoSui();
        yearEStars.set破碎(doNullStr(poSui));

        String tianKong = vo.getTianKong();
        yearEStars.set天空(doNullStr(tianKong));

        String yueDe = vo.getYueDe();
        yearEStars.set月德(doNullStr(yueDe));

        /* 天才、天寿、截路、空亡、旬空：由命宫 / 身宫 / 年干 / 年支推算（与《紫微斗数全书》一致） */
        Map<String, String> extraYearStars = PsaDataCal.getExtraYearStars(
                responseVo.get命宫(), responseVo.get身宫(), yearStemOfPillar(responseVo.get四柱年()), responseVo.get年支());

        String tianCai = extraYearStars.get(PsaCons.TIAN_CAI_STAR);
        yearEStars.set天才(doNullStr(tianCai));

        String tianShou = extraYearStars.get(PsaCons.TIAN_SHOU_STAR);
        yearEStars.set天寿(doNullStr(tianShou));

        String jieLu = extraYearStars.get(PsaCons.JIE_LU_STAR);
        yearEStars.set截路(doNullStr(jieLu));

        String kongWang = extraYearStars.get(PsaCons.KONG_WANG_STAR);
        yearEStars.set空亡(doNullStr(kongWang));

        String xunKong = extraYearStars.get(PsaCons.XUN_KONG_STAR);
        yearEStars.set旬空(doNullStr(xunKong));

        responseVo.set年支定诸星(yearEStars);
    }

    /**
     * 取四柱年干支中的年干（四柱年为「年干+年支」两字）
     */
    private String yearStemOfPillar(String yearPillar) {
        return (yearPillar != null && yearPillar.length() >= 1) ? yearPillar.substring(0, 1) : PsaCons.NULL_STR;
    }

    /**
     * 年干定诸星
     */
    private void setYearHStars(PsaResVo responseVo, YearHStarsVo vo) {

        YearHStars yearHStars = new YearHStars();

        String luCun = vo.getLuCun();
        yearHStars.set禄存(doNullStr(luCun));

        String qingYang = vo.getQingYang();
        yearHStars.set擎羊(doNullStr(qingYang));

        String tuoLuo = vo.getTuoLuo();
        yearHStars.set陀罗(doNullStr(tuoLuo));

        String tianKui = vo.getTianKui();
        yearHStars.set天魁(doNullStr(tianKui));

        String tianYue = vo.getTianYue();
        yearHStars.set天钺(doNullStr(tianYue));

        String huaLu = vo.getHuaLu();
        yearHStars.set化禄(doNullStr(huaLu));

        String huaQuan = vo.getHuaQuan();
        yearHStars.set化权(doNullStr(huaQuan));

        String huaKe = vo.getHuaKe();
        yearHStars.set化科(doNullStr(huaKe));

        String huaJi = vo.getHuaJi();
        yearHStars.set化忌(doNullStr(huaJi));

        String tianGuan = vo.getTianGuan();
        yearHStars.set天官(doNullStr(tianGuan));

        String tianFu = vo.getTianFu();
        yearHStars.set天福(doNullStr(tianFu));

        String tianChu = vo.getTianChu();
        yearHStars.set天厨(doNullStr(tianChu));

        responseVo.set年干定诸星(yearHStars);
    }

    /**
     * 根据生月定诸星
     */
    private void setMonthOfBirthStars(PsaResVo responseVo, MonthOfBirthStarsVo vo, String monthOfBirth) {

        MonthOfBirthStars shengYueStars = new MonthOfBirthStars();

        String zuoFu = vo.getZuoFu();
        shengYueStars.set左辅(doNullStr(zuoFu));

        String youBi = vo.getYouBi();
        shengYueStars.set右弼(doNullStr(youBi));

        String tianXing = vo.getTianXing();
        shengYueStars.set天刑(doNullStr(tianXing));

        String tianYao = vo.getTianYao();
        shengYueStars.set天姚(doNullStr(tianYao));

        String tianWu = vo.getTianWu();
        shengYueStars.set天巫(doNullStr(tianWu));

        String tianYue = vo.getTianYue();
        shengYueStars.set天月(doNullStr(tianYue));

        String yinSha = vo.getYinSha();
        shengYueStars.set阴煞(doNullStr(yinSha));

        /* 解神（月系）：由生月推落宫 */
        String yueJieShen = PsaDataCal.getYueJieShen(monthOfBirth);
        shengYueStars.set解神(doNullStr(yueJieShen));

        responseVo.set生月定诸星(shengYueStars);
    }

    /**
     * 根据生时地支 年支定诸星
     */
    private void setHourOfBirthStars(PsaResVo responseVo, HourOfBirthStarsVo vo) {

        HourOfBirthStars hourOfBirthStars = new HourOfBirthStars();

        String wenChang = vo.getWenChang();
        hourOfBirthStars.set文昌(doNullStr(wenChang));

        String wenQu = vo.getWenQu();
        hourOfBirthStars.set文曲(doNullStr(wenQu));

        String huoXing = vo.getHuoXing();
        hourOfBirthStars.set火星(doNullStr(huoXing));

        String lingXing = vo.getLingXing();
        hourOfBirthStars.set铃星(doNullStr(lingXing));

        String taiFu = vo.getTaiFu();
        hourOfBirthStars.set台辅(doNullStr(taiFu));

        String fengHao = vo.getFengHao();
        hourOfBirthStars.set封诰(doNullStr(fengHao));

        String diKong = vo.getDiKong();
        hourOfBirthStars.set地空(doNullStr(diKong));

        String diJie = vo.getDiJie();
        hourOfBirthStars.set地劫(doNullStr(diJie));

        responseVo.set生时定诸星(hourOfBirthStars);
    }

    /**
     * 天府诸星
     */
    private void setTianFuDecideStars(PsaResVo responseVo, TianFuStarsVo vo) {

        TianFuStars tianFuStars = new TianFuStars();

        String taiYin = vo.getTaiYin();
        tianFuStars.set太阴(doNullStr(taiYin));

        String tanLang = vo.getTanLang();
        tianFuStars.set贪狼(doNullStr(tanLang));

        String qiSha = vo.getQiSha();
        tianFuStars.set七杀(doNullStr(qiSha));

        String juMen = vo.getJuMen();
        tianFuStars.set巨门(doNullStr(juMen));

        String tianLiang = vo.getTianLiang();
        tianFuStars.set天梁(doNullStr(tianLiang));

        String tianXiang = vo.getTianXiang();
        tianFuStars.set天相(doNullStr(tianXiang));

        String poJun = vo.getPoJun();
        tianFuStars.set破军(doNullStr(poJun));

        responseVo.set天府定诸星(tianFuStars);
    }

    /**
     * 紫微诸星
     */
    private void setSPSStars(PsaResVo responseVo, SPSDecideStarsVo vo) {

        SPSDecideStars ziWeiStars = new SPSDecideStars();

        String tianJi = vo.getTianJi();
        ziWeiStars.set天机星(doNullStr(tianJi));

        String taiYang = vo.getTaiYang();
        ziWeiStars.set太阳星(doNullStr(taiYang));

        String lianZhen = vo.getLianZhen();
        ziWeiStars.set廉贞星(doNullStr(lianZhen));

        String wuQu = vo.getWuQu();
        ziWeiStars.set武曲星(doNullStr(wuQu));

        String tianFu = vo.getTianFu();
        ziWeiStars.set天府星(doNullStr(tianFu));

        String tianTong = vo.getTianTong();
        ziWeiStars.set天同星(doNullStr(tianTong));

        responseVo.set紫微定诸星(ziWeiStars);
    }

    /**
     * 设置12地支宫中的10天干
     */
    private void setGong12TianGan(PsaResVo responseVo, YearHPalace12Vo yearHPalace12Vo) {
        YearHDecidePalace12 tianGanIn12Gong = new YearHDecidePalace12();

        // 子宫
        String zi = yearHPalace12Vo.getZi();
        tianGanIn12Gong.set子(doNullStr(zi));

        // 丑
        String chou = yearHPalace12Vo.getChou();
        tianGanIn12Gong.set丑(doNullStr(chou));

        // 寅
        String yin = yearHPalace12Vo.getYin();
        tianGanIn12Gong.set寅(doNullStr(yin));

        // 卯
        String mao = yearHPalace12Vo.getMao();
        tianGanIn12Gong.set卯(doNullStr(mao));

        // 辰
        String chen = yearHPalace12Vo.getChen();
        tianGanIn12Gong.set辰(doNullStr(chen));

        // 巳
        String si = yearHPalace12Vo.getSi();
        tianGanIn12Gong.set巳(doNullStr(si));

        // 午
        String wu = yearHPalace12Vo.getWu();
        tianGanIn12Gong.set午(doNullStr(wu));

        // 未
        String wei = yearHPalace12Vo.getWei();
        tianGanIn12Gong.set未(doNullStr(wei));

        // 申
        String shen = yearHPalace12Vo.getShen();
        tianGanIn12Gong.set申(doNullStr(shen));

        // 酉
        String you = yearHPalace12Vo.getYou();
        tianGanIn12Gong.set酉(doNullStr(you));

        // 戌
        String xu = yearHPalace12Vo.getXu();
        tianGanIn12Gong.set戌(doNullStr(xu));

        // 亥
        String hai = yearHPalace12Vo.getHai();
        tianGanIn12Gong.set亥(doNullStr(hai));

        responseVo.set天干在十二宫(tianGanIn12Gong);
    }

    /**
     * 定十二宫
     */
    private void sePalace12(PsaResVo responseVo, Palace12Vo place12Vo) {
        // 兄弟
        String xiongDi = place12Vo.getXiongDi();
        responseVo.set兄弟(xiongDi);

        // 夫妻
        String fuQi = place12Vo.getFuQi();
        responseVo.set夫妻(doNullStr(fuQi));

        // 子女
        String ziNv = place12Vo.getZiNv();
        responseVo.set子女(doNullStr(ziNv));

        // 财帛
        String caiBo = place12Vo.getCaiBo();
        responseVo.set财帛(doNullStr(caiBo));

        // 疾厄
        String jie = place12Vo.getJie();
        responseVo.set疾厄(doNullStr(jie));

        // 迁移
        String qianYi = place12Vo.getQianYi();
        responseVo.set迁移(doNullStr(qianYi));

        // 奴仆
        String nuPu = place12Vo.getNuPu();
        responseVo.set交友(doNullStr(nuPu));

        // 事业
        String shiYe = place12Vo.getShiYe();
        responseVo.set事业(doNullStr(shiYe));

        // 福德
        String fuDe = place12Vo.getFuDe();
        responseVo.set福德(doNullStr(fuDe));

        // 父母
        String fuMu = place12Vo.getFuMu();
        responseVo.set父母(doNullStr(fuMu));

        // 田宅
        String tianZhai = place12Vo.getTianZhai();
        responseVo.set田宅(doNullStr(tianZhai));
    }

}
