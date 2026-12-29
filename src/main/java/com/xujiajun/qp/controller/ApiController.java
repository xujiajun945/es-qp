package com.xujiajun.qp.controller;

import com.xujiajun.core.entity.ResponseData;
import com.xujiajun.qp.compose.service.DemoChatService;
import com.xujiajun.qp.compose.service.DemoQPRouteService;
import com.xujiajun.qp.compose.service.DemoSearchService;
import com.xujiajun.qp.model.ProductExtractResult;
import com.xujiajun.qp.model.dto.ChatMetaDTO;
import com.xujiajun.qp.model.vo.LlmIntentVO;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping(value = "/api")
public class ApiController {

    private final DemoChatService demoChatService;
    private final DemoSearchService demoSearchService;
    private final DemoQPRouteService qpRouteService;

    public ApiController(DemoChatService demoChatService,
                         DemoSearchService demoSearchService,
                         DemoQPRouteService qpRouteService) {
        this.demoChatService = demoChatService;
        this.demoSearchService = demoSearchService;
        this.qpRouteService = qpRouteService;
    }

    @GetMapping(value = "/chat/sync")
    public ResponseData<String> syncChatDemo(@RequestParam("message") String message) {
        String res = demoChatService.syncChat("电商智能导购助手", message);
        return ResponseData.success(res);
    }

    @GetMapping(value = "/chat/meta")
    public ResponseData<ChatMetaDTO> syncChatData(@RequestParam("message") String message) {
        return ResponseData.success(demoChatService.getChatMeta("电商智能导购助手", message));
    }

    @GetMapping(value = "/chat/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamChatDemo(@RequestParam("message") String message) {
        return demoChatService.streamChat("电商智能导购助手", message);
    }

    @GetMapping(value = "/chat/extract")
    public ResponseData<ProductExtractResult> extractDemo(@RequestParam("query") String query) {
        return ResponseData.success(demoSearchService.tryExtract(query)
                .orElseGet(ProductExtractResult::empty));
    }

    @GetMapping(value = "/qp/route")
    public ResponseData<LlmIntentVO> intentDemo(@RequestParam("query") String query) {
        return ResponseData.success(qpRouteService.route(query));
    }
}
