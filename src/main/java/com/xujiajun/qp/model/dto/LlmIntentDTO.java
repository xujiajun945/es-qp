package com.xujiajun.qp.model.dto;

import com.xujiajun.qp.model.constant.QueryIntent;

public record LlmIntentDTO(
        // 实际执行的意图路由，因为大模型判断不一定准确，会有兜底逻辑
        QueryIntent routedIntent,
        QueryIntent intent,
        Double confidence,
        String reason,
        // "RULE"(规则命中) 或 "LLM"(大模型命中) 或 "FALLBACK"
        String source,
        // 耗时，单位毫秒
        Long costMs
) {
}
