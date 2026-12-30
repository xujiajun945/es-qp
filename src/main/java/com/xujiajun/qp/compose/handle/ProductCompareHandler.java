package com.xujiajun.qp.compose.handle;

import com.xujiajun.qp.model.IntentHandleResult;
import com.xujiajun.qp.model.constant.QueryIntent;
import com.xujiajun.qp.model.dto.LlmIntentDTO;
import com.xujiajun.qp.model.dto.QueryRewriteDTO;
import org.springframework.stereotype.Service;

@Service
public class ProductCompareHandler implements IntentHandler {

    @Override
    public QueryIntent intent() {
        return QueryIntent.PRODUCT_COMPARE;
    }

    @Override
    public IntentHandleResult handle(QueryRewriteDTO queryRewriteDTO, LlmIntentDTO intentDTO) {
        return IntentHandleResult.fromIntentAndSearchResult(queryRewriteDTO, intentDTO, null, "product compare res");
    }
}
