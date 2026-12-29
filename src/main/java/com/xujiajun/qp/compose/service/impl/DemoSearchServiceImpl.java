package com.xujiajun.qp.compose.service.impl;

import com.xujiajun.qp.compose.manager.LlmQueryManager;
import com.xujiajun.qp.compose.service.DemoSearchService;
import com.xujiajun.qp.model.LlmIntentOutput;
import com.xujiajun.qp.model.ProductExtractResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
public class DemoSearchServiceImpl implements DemoSearchService {

    private final LlmQueryManager llmQueryManager;

    public DemoSearchServiceImpl(LlmQueryManager llmQueryManager) {
        this.llmQueryManager = llmQueryManager;
    }

    @Value("classpath:prompts/product-extract-system.st")
    private Resource extractPrompt;
    @Value("classpath:prompts/intent-classify-system.st")
    private Resource intentPrompt;

    @Override
    public Optional<ProductExtractResult> tryExtract(String query) {
        try {
            return Optional.ofNullable(llmQueryManager.query(query, extractPrompt, ProductExtractResult.class));
        } catch (Exception e) {
            log.warn("大模型调用异常！query={}", query, e);
            return Optional.empty();
        }
    }

    @Override
    public Optional<LlmIntentOutput> tryIntent(String query) {
        try {
            return Optional.ofNullable(llmQueryManager.query(query, intentPrompt, LlmIntentOutput.class));
        } catch (Exception e) {
            log.warn("大模型调用异常！query={}", query, e);
            return Optional.empty();
        }
    }
}
