package com.xujiajun.qp.compose.handle;

import com.xujiajun.qp.compose.manager.LlmSearchManager;
import com.xujiajun.qp.model.IntentHandleResult;
import com.xujiajun.qp.model.SearchPlan;
import com.xujiajun.qp.model.constant.QueryIntent;
import com.xujiajun.qp.model.dto.LlmIntentDTO;
import com.xujiajun.qp.model.dto.QueryRewriteDTO;
import org.springframework.stereotype.Service;

@Service
public class ProductSearchHandler implements IntentHandler {

    private final LlmSearchManager llmSearchManager;

    public ProductSearchHandler(LlmSearchManager llmSearchManager) {
        this.llmSearchManager = llmSearchManager;
    }

    @Override
    public QueryIntent intent() {
        return QueryIntent.PRODUCT_SEARCH;
    }

    @Override
    public IntentHandleResult handle(QueryRewriteDTO rewriteResult, LlmIntentDTO intentDTO) {
        SearchPlan searchPlan = llmSearchManager.trySearchPlan(rewriteResult.rewrittenQuery())
                .orElseGet(() -> SearchPlan.fallback(rewriteResult.rewrittenQuery()));
        return IntentHandleResult
                .fromIntentAndSearchResult(rewriteResult, intentDTO, searchPlan, "product search res");
    }
}
