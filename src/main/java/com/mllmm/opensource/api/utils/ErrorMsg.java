package com.mllmm.opensource.api.utils;

/**
 * 统一错误文案
 *
 * @author mango
 * {@code @date} 2025/4/17 11:13
 */
public class ErrorMsg {

    /**
     * 日期格式错误
     */
    public static final String INVALID_DATE_TIME_FORMAT = "日期格式错误";

    /**
     * 性别格式错误
     */
    public static final String INVALID_GENDER_FORMAT = "性别格式错误";

    /**
     * 性别不可为空
     */
    public static final String GENDER_NOT_NULL = "性别不可为空";

    /**
     * 日期不可为空
     */
    public static final String DATE_NOT_NULL = "日期不可为空";

    /**
     * 日期超出可排盘范围
     *
     * <p>与 {@link VerifyRequestParams} 的支持区间常量拼接，避免两处范围写死产生漂移。</p>
     */
    public static final String DATE_OUT_OF_RANGE =
            "日期超出可排盘范围（" + VerifyRequestParams.MIN_SUPPORTED_DATE
                    + " 至 " + VerifyRequestParams.MAX_SUPPORTED_DATE + "）";

    /**
     * 排盘失败（技术异常统一兜底文案，避免内部异常信息外泄）
     */
    public static final String ARRANGE_FAILED = "排盘失败";

    /**
     * 系统码异常
     */
    public static final String SYS_CODE_ERROR = "系统码错误";

    /**
     * 请求参数不可为空
     */
    public static final String REQUEST_PARAM_NOT_NULL = "请求参数不可为空";

    /**
     * 解盘失败（模型调用/输出收口异常统一兜底文案，避免内部异常信息外泄）
     */
    public static final String ANALYSIS_FAILED = "解盘失败";
}
