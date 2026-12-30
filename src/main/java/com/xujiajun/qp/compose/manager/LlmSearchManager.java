package com.xujiajun.qp.compose.manager;

import com.xujiajun.qp.model.LlmIntentOutput;
import com.xujiajun.qp.model.ProductExtractResult;
import com.xujiajun.qp.model.QueryRewriteResult;
import com.xujiajun.qp.model.SearchPlan;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
public class LlmSearchManager {

    private final LlmQueryManager llmQueryManager;

    public LlmSearchManager(LlmQueryManager llmQueryManager) {
        this.llmQueryManager = llmQueryManager;
    }

    @Value("classpath:prompts/product-extract-system.st")
    private Resource extractPrompt;
    @Value("classpath:prompts/intent-classify-system.st")
    private Resource intentPrompt;
    @Value("classpath:prompts/query-rewrite-system.st")
    private Resource queryRewritePrompt;
    @Value("classpath:prompts/product-search-plan-system.st")
    private Resource searchPlanPrompt;

    public Optional<ProductExtractResult> tryExtract(String query) {
        try {
            return Optional.ofNullable(llmQueryManager.query(query, extractPrompt, ProductExtractResult.class));
        } catch (Exception e) {
            log.warn("大模型调用异常！query={}", query, e);
            return Optional.empty();
        }
    }

    public Optional<LlmIntentOutput> tryIntent(String query) {
        try {
            return Optional.ofNullable(llmQueryManager.query(query, intentPrompt, LlmIntentOutput.class));
        } catch (Exception e) {
            log.warn("大模型调用异常！query={}", query, e);
            return Optional.empty();
        }
    }

    public Optional<QueryRewriteResult> tryRewrite(String history, String query) {
        try {
            return Optional.ofNullable(llmQueryManager.queryRewrite(history, query, queryRewritePrompt, QueryRewriteResult.class));
        } catch (Exception e) {
            log.warn("大模型调用重写异常！history={}, query={}", history, query, e);
            return Optional.empty();
        }
    }

    public Optional<SearchPlan> trySearchPlan(String query) {
        try {
            return Optional.ofNullable(llmQueryManager.query(query, searchPlanPrompt, SearchPlan.class));
        } catch (Exception e) {
            log.warn("大模型调用搜索计划异常！query={}", query, e);
            return Optional.empty();
        }
    }
}
