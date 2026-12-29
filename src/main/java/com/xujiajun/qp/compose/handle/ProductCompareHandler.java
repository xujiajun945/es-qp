package com.xujiajun.qp.compose.handle;

import com.xujiajun.qp.model.constant.QueryIntent;
import com.xujiajun.qp.model.dto.LlmIntentDTO;
import org.springframework.stereotype.Service;

@Service
public class ProductCompareHandler implements IntentHandler {

    @Override
    public QueryIntent intent() {
        return QueryIntent.PRODUCT_COMPARE;
    }

    @Override
    public String handle(String query, LlmIntentDTO intentDTO) {
        return "product compare res";
    }
}
