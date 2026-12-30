package com.xujiajun.qp.compose.service.impl;

import com.xujiajun.qp.compose.handle.IntentRouter;
import com.xujiajun.qp.compose.manager.QPRouteManager;
import com.xujiajun.qp.compose.service.DemoQPRouteService;
import com.xujiajun.qp.model.IntentHandleResult;
import com.xujiajun.qp.model.QueryRewriteResult;
import com.xujiajun.qp.model.dto.LlmIntentDTO;
import com.xujiajun.qp.model.dto.QueryRewriteDTO;
import com.xujiajun.qp.model.vo.LlmIntentVO;
import org.springframework.stereotype.Service;

@Service
public class DemoQPRouteServiceImpl implements DemoQPRouteService {

    private final QPRouteManager qpRouteManager;
    private final IntentRouter intentRouter;

    public DemoQPRouteServiceImpl(QPRouteManager qpRouteManager,
                                  IntentRouter intentRouter) {
        this.qpRouteManager = qpRouteManager;
        this.intentRouter = intentRouter;
    }

    @Override
    public LlmIntentVO route(String query) {
        // 之前没有rewrite，mock一个
        QueryRewriteDTO queryRewriteDTO = QueryRewriteDTO.of(query, QueryRewriteResult.fallback(query));
        LlmIntentDTO llmIntentDTO = qpRouteManager.routeQuery(queryRewriteDTO.rewrittenQuery());
        IntentHandleResult handleResult = intentRouter.handle(queryRewriteDTO, llmIntentDTO);
        return new LlmIntentVO(llmIntentDTO.routedIntent().name(), llmIntentDTO.confidence(),
                llmIntentDTO.reason(), llmIntentDTO.source(), llmIntentDTO.costMs(), handleResult.handlerResult());
    }
}
