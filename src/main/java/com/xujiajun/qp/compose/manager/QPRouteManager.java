package com.xujiajun.qp.compose.manager;

import com.xujiajun.qp.compose.handle.RuleIntentClassifier;
import com.xujiajun.qp.model.LlmIntentOutput;
import com.xujiajun.qp.model.constant.QueryIntent;
import com.xujiajun.qp.model.dto.LlmIntentDTO;
import org.springframework.stereotype.Component;

@Component
public class QPRouteManager {

    private final RuleIntentClassifier ruleIntentClassifier;
    private final LlmSearchManager llmSearchManager;

    public QPRouteManager(RuleIntentClassifier ruleIntentClassifier,
                          LlmSearchManager llmSearchManager) {
        this.ruleIntentClassifier = ruleIntentClassifier;
        this.llmSearchManager = llmSearchManager;
    }

    public LlmIntentDTO routeQuery(String query) {
        long start = System.currentTimeMillis();
        return ruleIntentClassifier.classify(query)
                // Rule拦截不了，使用llm能力判断
                .orElseGet(() -> llmSearchManager.tryIntent(query)
                        .map(intentOutput -> {
                            QueryIntent routedIntent = routeQueryIntent(intentOutput);
                            return new LlmIntentDTO(routedIntent, intentOutput.intent(), intentOutput.confidence(),
                                    intentOutput.reason(), "LLM", System.currentTimeMillis() - start);
                        })
                        .orElseGet(() -> {
                            LlmIntentOutput fallback = LlmIntentOutput.empty();
                            return new LlmIntentDTO(fallback.intent(), fallback.intent(), fallback.confidence(), fallback.reason(),
                                    "FALLBACK", System.currentTimeMillis() - start);
                        }));
    }

    public QueryIntent routeQueryIntent(LlmIntentOutput intentOutput) {
        return intentOutput.confidence() != null && intentOutput.confidence() < 0.6d
                ? QueryIntent.PRODUCT_SEARCH
                : intentOutput.intent();
    }
}
