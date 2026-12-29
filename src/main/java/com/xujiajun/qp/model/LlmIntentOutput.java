package com.xujiajun.qp.model;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.xujiajun.qp.model.constant.QueryIntent;

public record LlmIntentOutput(
        @JsonPropertyDescription("意图, PRODUCT_SEARCH: 商品搜索, POLICY_QA: 售后政策问答, PRODUCT_COMPARE: 商品比较, CHITCHAT: 闲聊")
        QueryIntent intent,

        @JsonPropertyDescription("置信度，范围 0.0 - 1.0")
        Double confidence,

        @JsonPropertyDescription("原因, 用一句话简短说明判断该意图的理由，便于日志排障")
        String reason
) {

    public LlmIntentOutput(QueryIntent intent, Double confidence, String reason) {
        this.intent = intent == null ? QueryIntent.PRODUCT_SEARCH : intent;
        this.confidence = confidence == null ? 0.0 : confidence;
        this.reason = reason == null ? "" : reason;
    }

    public static LlmIntentOutput empty() {
        return new LlmIntentOutput(QueryIntent.PRODUCT_SEARCH, 0.0, "调用失败兜底");
    }
}
