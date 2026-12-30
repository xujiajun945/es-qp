package com.xujiajun.qp.model.constant;

public enum QueryIntent {
    PRODUCT_SEARCH,
    POLICY_QA,
    PRODUCT_COMPARE,
    CHITCHAT;

    public static boolean needRecordHistory(QueryIntent queryIntent) {
        return queryIntent == PRODUCT_COMPARE
                || queryIntent == POLICY_QA
                || queryIntent == PRODUCT_SEARCH;
    }
}
