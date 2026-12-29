package com.xujiajun.qp.model.dto;

import com.xujiajun.qp.model.constant.QueryIntent;

public record LlmIntentDTO(
        QueryIntent intent,
        Double confidence,
        String reason,
        // "RULE"(规则命中) 或 "LLM"(大模型命中) 或 "FALLBACK"
        String source,
        // 耗时，单位毫秒
        Long costMs
) {
}
