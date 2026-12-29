package com.xujiajun.qp.compose.service;

import com.xujiajun.qp.model.vo.LlmIntentVO;

public interface DemoQPRouteService {

    LlmIntentVO route(String query);
}
