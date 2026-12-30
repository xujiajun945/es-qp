package com.xujiajun.qp.compose.service.impl;

import com.xujiajun.qp.compose.handle.IntentRouter;
import com.xujiajun.qp.compose.manager.LlmSearchManager;
import com.xujiajun.qp.compose.manager.QPRouteManager;
import com.xujiajun.qp.compose.manager.SessionMemoryManager;
import com.xujiajun.qp.compose.service.DemoParseService;
import com.xujiajun.qp.configuration.AsyncUtils;
import com.xujiajun.qp.model.IntentHandleResult;
import com.xujiajun.qp.model.QueryRewriteResult;
import com.xujiajun.qp.model.constant.QueryIntent;
import com.xujiajun.qp.model.dto.LlmIntentDTO;
import com.xujiajun.qp.model.dto.QueryRewriteDTO;
import jakarta.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class DemoParseServiceImpl implements DemoParseService {

    private final SessionMemoryManager sessionMemoryManager;
    private final LlmSearchManager llmSearchManager;
    private final IntentRouter intentRouter;
    private final QPRouteManager qpRouteManager;

    public DemoParseServiceImpl(SessionMemoryManager sessionMemoryManager,
                                LlmSearchManager llmSearchManager,
                                IntentRouter intentRouter,
                                QPRouteManager qpRouteManager) {
        this.sessionMemoryManager = sessionMemoryManager;
        this.llmSearchManager = llmSearchManager;
        this.intentRouter = intentRouter;
        this.qpRouteManager = qpRouteManager;
    }

    @Override
    public IntentHandleResult parse(String sessionId, String userQuery) {
        // 获取用户历史对话
        String history = history(sessionId);
        // llm改写
        QueryRewriteDTO rewriteResult = Optional.ofNullable(history)
                .map(h -> llmSearchManager.tryRewrite(h, userQuery)
                        .map(r -> QueryRewriteDTO.of(userQuery, r))
                        .orElseGet(() -> QueryRewriteDTO.of(userQuery, QueryRewriteResult.fallback(userQuery))))
                .orElseGet(() -> QueryRewriteDTO.of(userQuery, QueryRewriteResult.firstTurn(userQuery)));
        log.info("用户输入改写：rewritten={}, originQuery={}, rewrittenQuery={}, reason={}",
                rewriteResult.rewritten(), rewriteResult.originQuery(), rewriteResult.rewrittenQuery(), rewriteResult.reason());
        // 复用能力，根据改写后的用户输入拿结果
        LlmIntentDTO llmIntentDTO = qpRouteManager.routeQuery(rewriteResult.rewrittenQuery());
        IntentHandleResult handleResult = intentRouter.handle(rewriteResult, llmIntentDTO);
        // 根据QueryIntent决定是否记录历史对话
        if (QueryIntent.needRecordHistory(llmIntentDTO.routedIntent())) {
            // 追加对话内容进redis
            AsyncUtils.execute(
                    () -> sessionMemoryManager.appendTurn(sessionId, rewriteResult.rewrittenQuery(), handleResult.handlerResult()),
                    exception -> log.warn("append dialog content to redis failed", exception)
            );
        }
        return handleResult;
    }

    @Override
    public void clearHistory(String sessionId) {
        sessionMemoryManager.clear(sessionId);
    }

    private @Nullable String history(String sessionId) {
        try {
            List<String> history = sessionMemoryManager.getHistory(sessionId);
            return history.isEmpty() ? null : String.join("\n", history);
        } catch (Exception e) {
            log.error("获取历史对话异常：{}", e.getMessage());
            return null;
        }
    }
}
