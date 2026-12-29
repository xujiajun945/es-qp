package com.xujiajun.qp.compose.service.impl;

import com.xujiajun.qp.compose.handle.IntentRouter;
import com.xujiajun.qp.compose.handle.RuleIntentClassifier;
import com.xujiajun.qp.compose.service.DemoQPRouteService;
import com.xujiajun.qp.compose.service.DemoSearchService;
import com.xujiajun.qp.model.LlmIntentOutput;
import com.xujiajun.qp.model.constant.QueryIntent;
import com.xujiajun.qp.model.dto.LlmIntentDTO;
import com.xujiajun.qp.model.vo.LlmIntentVO;
import org.springframework.stereotype.Service;

@Service
public class DemoQPRouteServiceImpl implements DemoQPRouteService {

    private final RuleIntentClassifier ruleIntentClassifier;
    private final DemoSearchService searchService;
    private final IntentRouter intentRouter;

    public DemoQPRouteServiceImpl(RuleIntentClassifier ruleIntentClassifier,
                                  DemoSearchService searchService,
                                  IntentRouter intentRouter) {
        this.ruleIntentClassifier = ruleIntentClassifier;
        this.searchService = searchService;
        this.intentRouter = intentRouter;
    }

    @Override
    public LlmIntentVO route(String query) {
        long start = System.currentTimeMillis();
        LlmIntentDTO classify = ruleIntentClassifier.classify(query)
                .orElseGet(() -> searchService.tryIntent(query)
                       .map(intentOutput ->
                               new LlmIntentDTO(intentOutput.intent(), intentOutput.confidence(),
                                       intentOutput.reason(), "LLM", System.currentTimeMillis() - start))
                       .orElseGet(() -> {
                           LlmIntentOutput fallback = LlmIntentOutput.empty();
                           return new LlmIntentDTO(fallback.intent(), fallback.confidence(), fallback.reason(),
                                   "FALLBACK", System.currentTimeMillis() - start);
                       }));
        String handleResult = intentRouter.handle(query, classify);
        String intent = classify.confidence() != null && classify.confidence() < 0.6d
                ? QueryIntent.PRODUCT_SEARCH.name()
                : classify.intent().name();
        return new LlmIntentVO(intent, classify.confidence(),
                classify.reason(), classify.source(), classify.costMs(), handleResult);
    }
}
