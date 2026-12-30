package com.xujiajun.qp.model.dto;

import com.xujiajun.qp.model.QueryRewriteResult;

public record QueryRewriteDTO(
        String originQuery,
        Boolean rewritten,
        String rewrittenQuery,
        String reason
) {

    public static QueryRewriteDTO of(String originQuery, QueryRewriteResult rewriteResult) {
        Boolean rewritten = rewriteResult.rewritten();
        String rewrittenQuery = rewriteResult.rewrittenQuery();
        String reason = rewriteResult.reason();
        return new QueryRewriteDTO(originQuery, rewritten, rewrittenQuery, reason);
    }
}
