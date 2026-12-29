package com.xujiajun.qp.model.vo;

public record LlmIntentVO(
        String intent,
        Double confidence,
        String reason,
        String source,
        Long costTime,
        String result
) {
}
