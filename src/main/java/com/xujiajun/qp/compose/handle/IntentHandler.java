package com.xujiajun.qp.compose.handle;

import com.xujiajun.qp.model.IntentHandleResult;
import com.xujiajun.qp.model.QueryRewriteResult;
import com.xujiajun.qp.model.constant.QueryIntent;
import com.xujiajun.qp.model.dto.LlmIntentDTO;
import com.xujiajun.qp.model.dto.QueryRewriteDTO;

public interface IntentHandler {

    QueryIntent intent();

    IntentHandleResult handle(QueryRewriteDTO query, LlmIntentDTO intentDTO);
}
