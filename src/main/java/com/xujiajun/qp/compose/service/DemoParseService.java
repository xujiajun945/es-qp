package com.xujiajun.qp.compose.service;

import com.xujiajun.qp.model.IntentHandleResult;

public interface DemoParseService {
    IntentHandleResult parse(String sessionId, String userQuery);

    void clearHistory(String sessionId);
}
