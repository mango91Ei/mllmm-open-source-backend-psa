package com.mllmm.opensource.api.psa.service;

import cn.hutool.core.bean.BeanUtil;
import com.mllmm.opensource.api.psa.constant.PsaDbData;
import com.mllmm.opensource.api.psa.model.po.DecideSPSPo;
import com.mllmm.opensource.api.psa.model.po.StartSmallLimitPo;
import com.mllmm.opensource.api.psa.model.vo.DecideSPSVo;
import com.mllmm.opensource.api.psa.model.vo.FiveElementSetVo;
import com.mllmm.opensource.api.psa.model.vo.HourOfBirthStarsVo;
import com.mllmm.opensource.api.psa.model.vo.MingShenGongVo;
import com.mllmm.opensource.api.psa.model.vo.MonthOfBirthStarsVo;
import com.mllmm.opensource.api.psa.model.vo.Palace12Vo;
import com.mllmm.opensource.api.psa.model.vo.SPSDecideStarsVo;
import com.mllmm.opensource.api.psa.model.vo.StartMaximumLimitVo;
import com.mllmm.opensource.api.psa.model.vo.StartSmallLimitVo;
import com.mllmm.opensource.api.psa.model.vo.TianFuStarsVo;
import com.mllmm.opensource.api.psa.model.vo.YearEStarsVo;
import com.mllmm.opensource.api.psa.model.vo.YearHPalace12Vo;
import com.mllmm.opensource.api.psa.model.vo.YearHStarsVo;
import com.mllmm.opensource.api.psa.model.vo.YearHVo;
import com.mllmm.opensource.api.psa.utils.PsaUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * 紫微斗数基础数据查询（唯一入口）
 *
 * @author mango
 */
@Service
public class PsaDataService {

    /**
     * 年干定阴阳五行（表 tian_gan）
     *
     * @param yearH 年干
     */
    public YearHVo decideYinYang(String yearH) {
        return first(PsaDbData.tianGan, item -> item.getName().equals(yearH), YearHVo.class);
    }

    /**
     * 根据{时支}{生月}定命宫身宫（表 ming_shen_gong）
     *
     * @param hourE       生时地支
     * @param monthOfBirth 生月（阿拉伯数字）
     */
    public MingShenGongVo decideMingShenGong(String hourE, String monthOfBirth) {
        return first(PsaDbData.mingShenGong,
                item -> item.getShengShi().equals(hourE) && item.getShengYue().equals(monthOfBirth),
                MingShenGongVo.class);
    }

    /**
     * 根据{命宫}定十二宫所在地支位（表 gong_12）
     *
     * @param mingGong 命宫
     */
    public Palace12Vo decideGong12(String mingGong) {
        return first(PsaDbData.gong12, item -> item.getMingGong().equals(mingGong), Palace12Vo.class);
    }

    /**
     * 根据{年干}定十二宫天干（表 nian_gan_gong_12）
     *
     * @param yearH 年干
     */
    public YearHPalace12Vo decideGong12ByYearH(String yearH) {
        return first(PsaDbData.nianGanGong12, item -> item.getNianGan().equals(yearH), YearHPalace12Vo.class);
    }

    /**
     * 根据{命宫}{年干}定五行局（表 wu_xing_ju）
     *
     * @param mingGong 命宫
     * @param yearH    年干
     */
    public FiveElementSetVo decideFiveElementSet(String mingGong, String yearH) {
        return first(PsaDbData.wuXingJu,
                item -> item.getMingGong().equals(mingGong) && item.getNianGan().equals(yearH),
                FiveElementSetVo.class);
    }

    /**
     * 根据{五行局}{生日}定紫微星所在宫位（表 zi_wei_xing）
     *
     * @param fiveElementSet 五行局
     * @param dayOfBirth     生日（农历，阿拉伯数字）
     */
    public DecideSPSVo decideSPS(String fiveElementSet, String dayOfBirth) {

        List<DecideSPSPo> matched =
                PsaDbData.ziWeiXing.stream()
                        .filter(item -> item.getFiveElementSet().equals(fiveElementSet))
                        .collect(Collectors.toList());

        DecideSPSVo vo = new DecideSPSVo();
        vo.setEarthlyBranches(PsaUtils.getSPSBelongE(matched.get(0), dayOfBirth));
        return vo;
    }

    /**
     * 随紫微星安诸星（表 zi_wei_stars）
     *
     * @param sps 紫微星所在地支
     */
    public SPSDecideStarsVo spsDecideStars(String sps) {
        return first(PsaDbData.ziWeiStars, item -> item.getSps().equals(sps), SPSDecideStarsVo.class);
    }

    /**
     * 根据{天府星所落宫位}定天府诸星（表 tian_fu_stars）
     *
     * @param tianFuXing 天府星所在地支
     */
    public TianFuStarsVo determineTianFuStars(String tianFuXing) {
        return first(PsaDbData.tianFuStars, item -> item.getTianFuDiZhi().equals(tianFuXing), TianFuStarsVo.class);
    }

    /**
     * 按{生时}{年支}定诸星（表 sheng_shi_stars）
     *
     * @param hourH 生时地支
     * @param yearH 年支
     */
    public HourOfBirthStarsVo decideHourOfBirthStars(String hourH, String yearH) {
        return first(PsaDbData.shengShiStars,
                item -> item.getNianZhi().equals(yearH) && item.getShiZhi().equals(hourH),
                HourOfBirthStarsVo.class);
    }

    /**
     * 按{生月}定诸星（表 sheng_yue_stars）
     *
     * @param monthOfBirth 生月（阿拉伯数字）
     */
    public MonthOfBirthStarsVo decideMonthOfBirthStars(String monthOfBirth) {
        return first(PsaDbData.shengYueStars, item -> item.getShengYue().equals(monthOfBirth), MonthOfBirthStarsVo.class);
    }

    /**
     * 按{年干}定诸星（表 nian_gan_stars）
     *
     * @param yearH 年干
     */
    public YearHStarsVo decideYearHStars(String yearH) {
        return first(PsaDbData.nianGanStars, item -> item.getNianGan().equals(yearH), YearHStarsVo.class);
    }

    /**
     * 按{年支}定诸星（表 nian_zhi_stars）
     *
     * @param yearE 年支
     */
    public YearEStarsVo decideYearEStars(String yearE) {
        return first(PsaDbData.nianZhiStars, item -> item.getNianZhi().equals(yearE), YearEStarsVo.class);
    }

    /**
     * 起大限（表 qi_da_xian）
     *
     * @param fiveElementSet 五行局
     * @param sexAttribute   阴阳（阴男阴女 / 阳男阳女）
     */
    public StartMaximumLimitVo startMaximumLimit(String fiveElementSet, String sexAttribute) {
        return first(PsaDbData.qiDaXian,
                item -> item.getFiveElementSet().equals(fiveElementSet) && item.getSexAttribute().equals(sexAttribute),
                StartMaximumLimitVo.class);
    }

    /**
     * 起小限（表 qi_xiao_xian）
     *
     * @param yearH  年支
     * @param gender 性别
     */
    public List<StartSmallLimitVo> startSmallLimit(String yearH, String gender) {

        List<StartSmallLimitPo> matched =
                PsaDbData.qiXiaoXian.stream()
                        .filter(item -> item.getYearH().equals(yearH) && item.getGender().equals(gender))
                        .collect(Collectors.toList());

        return BeanUtil.copyToList(matched, StartSmallLimitVo.class);
    }

    /**
     * 在内存数据源中过滤出首条记录并转为 VO。
     *
     * <p>语义与合并前各 ServiceImpl 完全一致：先 {@code collect} 再取 {@code get(0)}，
     * 数据缺失时同样抛出 {@link IndexOutOfBoundsException}（基础表为全量硬编码，正常不会发生）。</p>
     */
    private static <P, V> V first(List<P> source, Predicate<P> filter, Class<V> voType) {
        List<P> matched = source.stream().filter(filter).collect(Collectors.toList());
        return BeanUtil.copyProperties(matched.get(0), voType);
    }
}
