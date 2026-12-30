package com.xujiajun.qp.compose.handle;

import com.xujiajun.qp.model.IntentHandleResult;
import com.xujiajun.qp.model.constant.QueryIntent;
import com.xujiajun.qp.model.dto.LlmIntentDTO;
import com.xujiajun.qp.model.dto.QueryRewriteDTO;
import org.springframework.stereotype.Service;

@Service
public class PolicyQAHandler implements IntentHandler {

    @Override
    public QueryIntent intent() {
        return QueryIntent.POLICY_QA;
    }

    @Override
    public IntentHandleResult handle(QueryRewriteDTO query, LlmIntentDTO intentDTO) {
        return IntentHandleResult.fromIntentAndSearchResult(query, intentDTO, null, "QA res");
    }
}
