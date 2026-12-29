package com.xujiajun.qp.compose.handle;

import com.xujiajun.qp.model.constant.QueryIntent;
import com.xujiajun.qp.model.dto.LlmIntentDTO;

public interface IntentHandler {

    QueryIntent intent();

    String handle(String query, LlmIntentDTO intentDTO);
}
