package com.xujiajun.qp.compose.handle;

import com.xujiajun.qp.model.IntentHandleResult;
import com.xujiajun.qp.model.constant.QueryIntent;
import com.xujiajun.qp.model.dto.LlmIntentDTO;
import com.xujiajun.qp.model.dto.QueryRewriteDTO;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class IntentRouter {

    private final Map<QueryIntent, IntentHandler> handlerMap;

    public IntentRouter(List<IntentHandler> handlers) {
        this.handlerMap = new EnumMap<>(QueryIntent.class);
        for (IntentHandler handler : handlers) {
            IntentHandler existed = this.handlerMap.putIfAbsent(handler.intent(), handler);
            if (existed != null) {
                throw new IllegalStateException("Duplicate handler for intent: " + handler.intent());
            }
        }

        for (QueryIntent intent : QueryIntent.values()) {
            if (!handlerMap.containsKey(intent)) {
                throw new IllegalStateException("Missing handler for intent: " + intent);
            }
        }
    }

    public IntentHandleResult handle(QueryRewriteDTO query, LlmIntentDTO intentDTO) {
        return handlerMap.get(intentDTO.routedIntent()).handle(query, intentDTO);
    }
}
