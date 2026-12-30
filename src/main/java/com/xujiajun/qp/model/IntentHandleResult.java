package com.xujiajun.qp.model;

import com.xujiajun.qp.model.dto.LlmIntentDTO;
import com.xujiajun.qp.model.dto.QueryRewriteDTO;

public record IntentHandleResult(
        String originalQuery,
        Boolean rewritten,
        String rewrittenQuery,
        LlmIntentDTO intentResult,
        SearchPlan searchPlan,
        String handlerResult
) {

    public static IntentHandleResult fromIntentAndSearchResult(QueryRewriteDTO rewriteResult,
                                                               LlmIntentDTO intent,
                                                               SearchPlan searchPlan,
                                                               String handlerResult) {
        return new IntentHandleResult(
                rewriteResult.originQuery(),
                rewriteResult.rewritten(),
                rewriteResult.rewrittenQuery(),
                intent,
                searchPlan,
                handlerResult
        );
    }
}
