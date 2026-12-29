package com.xujiajun.qp.compose.service;

import com.xujiajun.qp.model.LlmIntentOutput;
import com.xujiajun.qp.model.ProductExtractResult;

import java.util.Optional;

public interface DemoSearchService {

    Optional<ProductExtractResult> tryExtract(String query);

    Optional<LlmIntentOutput> tryIntent(String query);
}
