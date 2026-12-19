package com.mllmm.opensource.api.ollama.service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.mllmm.opensource.api.ollama.client.OllamaChatClient;
import com.mllmm.opensource.api.ollama.model.PsaAnalysisVo;
import com.mllmm.opensource.api.psa.model.vo.response.PsaModelInputVo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 紫微斗数模型解盘服务。
 *
 * <p>链路：23 字段投影入参（arrangeInModel 产物）→ 训练同构 prompt → Ollama 推理
 * → 确定性收口（字段重排 + 基础字段原样回填，解析文本与分数一个字不动）。</p>
 *
 * <p>SYSTEM_PROMPT / USER_TASK / FIELD_ORDER 与训练规范 scripts/json_schema.py 逐字一致，
 * 改动须同步训练侧，禁止单侧漂移。</p>
 *
 * @author mango
 */
@Service
public class PsaAnalysisService {

    /**
     * 出参 16 字段权威顺序（唯一真源：训练规范 json_schema.FIELD_ORDER）
     */
    static final String[] FIELD_ORDER = {
            "事业分数", "事业解析", "健康分数", "健康解析",
            "农历生辰", "命主性别", "命主生辰", "命格总览", "四柱信息",
            "婚姻分数", "婚姻解析", "当前十年大运分数", "当前十年大运解析",
            "财运分数", "财运解析", "适合方位",
    };

    /**
     * 基础字段：原样回填，不采信模型生成值
     */
    private static final List<String> BASE_FIELDS =
            Arrays.asList("农历生辰", "命主性别", "命主生辰", "四柱信息");

    private static final String SYSTEM_PROMPT = String.join("\n",
            "你是紫微斗数结构化解盘引擎，以倪海厦子午流注为主线。用户给出命主生辰、性别与完整入参（19001 查询结果投影：科权禄忌、命宫身宫、五行局阴阳、命主身主、四柱信息、农历生辰、先天卦后天卦、十二宫宫名天干主星诸星，以及预计算的时辰经络、当令脏腑、五行偏盛、四化落宫、空宫借宫）。",
            "数据纪律（最高优先级）：入参是唯一数据源。排盘已固定，你不得重新排盘、不得推算或更改宫位、地支、方位、星曜亮度与四化归属，不得补造入参中不存在的数据；只能引用入参中出现的星曜、宫名与预计算事实。若入参字段缺失或冲突，须在相关段落开头明确指出缺失内容及受影响的分析范围，不得臆测填补。",
            "事实遵从：涉及四化落宫的表述必须与入参「四化落宫」字段逐字一致；涉及空宫借星的表述必须与入参「空宫借宫」字段一致（对宫=本宫地支+6），禁止自行反查宫位或心算地支。",
            "固定方位表（常量，用于适合方位与方位表述）：子=正北,丑=北偏东,寅=东偏北,卯=正东,辰=东偏南,巳=南偏东,午=正南,未=南偏西,申=西偏南,酉=正西,戌=西偏北,亥=北偏西。",
            "你必须只输出一个 JSON 对象，包含且仅包含指定的 16 个字段，字段名与顺序严格一致，所有值均为字符串。",
            "基础字段（农历生辰/命主性别/命主生辰/四柱信息）按输入原样回填，不得改写。分数字段为 0-100 的数字字符串，保留一位小数。",
            "每段解析按以下六段次序写，句句相连，不加小标题、编号或 Markdown：",
            "(1)判断先行：首句即给出本盘或本领域的明确判断，并嵌入本盘独有事实（相关宫主星、四化落宫、时辰气机），不许空泛地写\"看某宫即可\"；",
            "(2)流注依据：说明当令经络、当令脏腑与四柱五行偏盛/偏枯如何定基调；",
            "(3)类象桥接：事业、婚姻、财运三段把经络类象映射到岗位、对话、取财场景；",
            "(4)星曜佐证：用一至两个相关宫的星曜作用与四化落宫作支撑，星曜只作佐证、不替判断；禁止使用任何固定套语收束，须用自然口语把星曜作用融入判断；",
            "(5)可操作收束：给出\"触发条件→动作\"的具体建议，免责只留半句；",
            "(6)分数依据：末句写\"评 X 分。\"，分数方向须与判断一致。",
            "主次纪律：主线只用子午流注（时辰→经络→脏腑→五行→类象）；仅当依据不足（缺时辰、时辰冲突、方位无类象、关键宫全空）时，直接说明\"依据不足\"并给出保守判断，不得引用任何书名、作者名、流派名或典籍名。",
            "硬禁止（违反即失败）：解析文本中不得出现任何书名、作者名、典籍名、流派名，也不得引用外来典籍作为依据；依据不足就直说依据不足并给保守判断。",
            "语言精炼：删开场白、过渡语、星曜基础科普与万能套话；命格总览、当前十年大运解析不超过500字，其余解析不超过330字。",
            "禁止输出任何解释、Markdown 标记、前后缀或旧格式。");

    private static final String USER_TASK =
            "请依据以下入参（唯一数据源，不得重新排盘或推算宫位方位），严格按 16 字段 JSON 输出解析结果。"
                    + "基础字段原样回填，分数为一位小数字符串；四化落宫与空宫借宫的表述须与入参预计算字段完全一致。"
                    + "每段解析依「判断先行→流注依据→类象桥接→星曜佐证→可操作收束→分数依据」次序写，"
                    + "主线为子午流注，依据不足时直接说明并给保守判断；不得出现任何书名、作者名或流派名。"
                    + "语言精炼，无套话与重复。";

    private final OllamaChatClient client;

    public PsaAnalysisService(OllamaChatClient client) {
        this.client = client;
    }

    /**
     * 解盘：23 字段投影入参 → 模型推理 → 16 字段收口结果
     */
    public PsaAnalysisVo analyze(PsaModelInputVo input) {

        long t0 = System.currentTimeMillis();
        String user = USER_TASK + "\n\n" + JSON.toJSONString(input);
        String raw = client.chat(SYSTEM_PROMPT, user);
        long elapsed = System.currentTimeMillis() - t0;

        List<String> notes = new ArrayList<>();
        return PsaAnalysisVo.builder()
                .raw(raw)
                .analysis(repair(raw, input, notes))
                .notes(notes)
                .modelElapsedMs(elapsed)
                .build();
    }

    /**
     * 确定性收口层（与训练侧 deterministic_fix.repair 同口径）：
     * 16 字段按 FIELD_ORDER 重排、丢弃未知字段、缺失补空串、
     * 基础字段用投影真值原样回填；解析文本与分数一个字不动。
     */
    private LinkedHashMap<String, String> repair(String raw, PsaModelInputVo input, List<String> notes) {

        JSONObject obj;
        try {
            obj = JSON.parseObject(extractJson(raw), Feature.OrderedField);
        } catch (JSONException e) {
            throw new OllamaChatClient.OllamaCallException("模型输出 JSON 解析失败: " + e.getMessage(), e);
        }

        LinkedHashMap<String, String> out = new LinkedHashMap<>();
        for (String field : FIELD_ORDER) {
            Object v = obj.get(field);
            if (v == null) {
                notes.add("缺失字段[" + field + "]，已补空串");
                out.put(field, "");
            } else {
                out.put(field, String.valueOf(v));
            }
        }
        for (String key : obj.keySet()) {
            if (!out.containsKey(key)) {
                notes.add("丢弃未知字段[" + key + "]");
            }
        }

        Map<String, String> truth = baseTruth(input);
        for (String field : BASE_FIELDS) {
            String expected = truth.get(field);
            if (expected != null && !expected.equals(out.get(field))) {
                notes.add("字段[" + field + "]与投影真值不一致，已原样回填");
                out.put(field, expected);
            }
        }
        return out;
    }

    /**
     * 从模型文本中提取 JSON 主体（容忍代码围栏与前后缀，仅取首个 { 至末个 }）
     */
    private static String extractJson(String raw) {
        String s = raw == null ? "" : raw.trim();
        int start = s.indexOf('{');
        int end = s.lastIndexOf('}');
        if (start < 0 || end <= start) {
            throw new OllamaChatClient.OllamaCallException("模型输出不含 JSON 对象");
        }
        return s.substring(start, end + 1);
    }

    /**
     * 基础字段真值（与训练 base_truth 同口径：命主生辰截到分钟）
     */
    private static Map<String, String> baseTruth(PsaModelInputVo in) {
        String birth = in.get出生();
        Map<String, String> t = new LinkedHashMap<>();
        t.put("农历生辰", in.get农历生辰());
        t.put("命主性别", in.get性别());
        t.put("命主生辰", birth != null && birth.length() > 16 ? birth.substring(0, 16) : birth);
        t.put("四柱信息", in.get四柱信息());
        return t;
    }
}
