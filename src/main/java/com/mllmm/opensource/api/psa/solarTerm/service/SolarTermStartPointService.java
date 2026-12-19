package com.mllmm.opensource.api.psa.solarTerm.service;

import com.mllmm.opensource.api.psa.solarTerm.model.SolarTermResponseVo;
import com.mllmm.opensource.api.psa.solarTerm.model.arrange.FortuneInfos;
import com.mllmm.opensource.api.psa.solarTerm.utils.SolarTermChangeUtil;
import com.mllmm.opensource.api.psa.solarTerm.utils.arrange.model.SolarTermLunarHEResult;
import com.mllmm.opensource.api.psa.solarTerm.utils.calculate.CalStartFortuneTimeX;
import com.mllmm.opensource.api.utils.HEChangeUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 起局
 *
 * @author mango
 * {@code @date} 2025/3/24 10:32
 */
@Slf4j
@Service
public class SolarTermStartPointService {

    public SolarTermResponseVo arrange(String date, String gender) throws Exception {

        log.info("排列日期:{}::性别:{}", date, gender);

        // 返回值接收
        SolarTermResponseVo responseVo = new SolarTermResponseVo();

        /* 1.定干支（取数前提：节气大运需要年干阴阳与月干支） */
        SolarTermLunarHEResult qmLunarHEResult = HEChangeUtils.generateHE(date);

        // 年干支
        String yearHE = qmLunarHEResult.getYearHE();
        responseVo.set年干支(yearHE);
        // 月干支
        String monthHE = qmLunarHEResult.getMonthHE();
        responseVo.set月干支(monthHE);
        // 日干支
        responseVo.set日干支(qmLunarHEResult.getDayHE());
        // 时干支
        responseVo.set时干支(qmLunarHEResult.getHourHE());
        // 农历日期 （年月日时）
        responseVo.set农历日期(qmLunarHEResult.getLunarDate());

        /* 2.节气大运：年干阴阳 vs 性别阴阳，双阳顺排、双阴顺排、阳阴逆排 */
        String yearH = yearHE.substring(0, 1);
        // 天干所属阴阳
        String heavenlyStemsYinYang = SolarTermChangeUtil.heavenlyStemsYinYang(yearH);
        // 性别所属阴阳
        String sexYinYang = SolarTermChangeUtil.sexYinYang(gender);

        boolean isClockwise = heavenlyStemsYinYang.equals(sexYinYang);
        // 转换为节气大运 一个干支管10年
        List<String> solarTermsFortune = SolarTermChangeUtil.getSolarTermsFortune(isClockwise, monthHE);
        responseVo.set节气大运表(solarTermsFortune);

        /* 3.算起运时间 */
        FortuneInfos startFortuneTimeInfo = CalStartFortuneTimeX.calculate(isClockwise, date);
        log.info("起运计算结果::{}", startFortuneTimeInfo);
        responseVo.set起运时间(startFortuneTimeInfo);

        log.info("排列结果::{}", responseVo);

        return responseVo;
    }
}
