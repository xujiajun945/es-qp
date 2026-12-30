package com.xujiajun.qp.model;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record QueryRewriteResult(

        @JsonPropertyDescription("是否结合历史进行了改写：true=已改写，false=独立新话题原样保留")
        Boolean rewritten,

        @JsonPropertyDescription("改写后的自包含完整查询词；若无需改写则原样返回当前用户输入")
        String rewrittenQuery,

        @JsonPropertyDescription("简短说明改写或未改写的原因，便于日志排障")
        String reason
) {

    public QueryRewriteResult(Boolean rewritten, String rewrittenQuery, String reason) {
        this.rewritten = rewritten != null && rewritten;
        this.rewrittenQuery = rewrittenQuery;
        this.reason = reason;
    }

    public static QueryRewriteResult fallback(String userQuery) {
        return new QueryRewriteResult(false, userQuery, "FALLBACK");
    }

    public static QueryRewriteResult firstTurn(String userQuery) {
        return new QueryRewriteResult(false, userQuery, "FIRST_TURN");
    }
}
