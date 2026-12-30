package com.xujiajun.qp.controller;

import com.xujiajun.core.entity.ResponseData;
import com.xujiajun.qp.compose.manager.LlmSearchManager;
import com.xujiajun.qp.compose.service.DemoChatService;
import com.xujiajun.qp.compose.service.DemoParseService;
import com.xujiajun.qp.compose.service.DemoQPRouteService;
import com.xujiajun.qp.model.IntentHandleResult;
import com.xujiajun.qp.model.ProductExtractResult;
import com.xujiajun.qp.model.dto.ChatMetaDTO;
import com.xujiajun.qp.model.vo.LlmIntentVO;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping(value = "/api")
public class ApiController {

    private final DemoChatService demoChatService;
    private final LlmSearchManager llmSearchManager;
    private final DemoQPRouteService qpRouteService;
    private final DemoParseService demoParseService;

    public ApiController(DemoChatService demoChatService,
                         LlmSearchManager llmSearchManager,
                         DemoQPRouteService qpRouteService,
                         DemoParseService demoParseService) {
        this.demoChatService = demoChatService;
        this.llmSearchManager = llmSearchManager;
        this.qpRouteService = qpRouteService;
        this.demoParseService = demoParseService;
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
        return ResponseData.success(llmSearchManager.tryExtract(query)
                .orElseGet(ProductExtractResult::empty));
    }

    @GetMapping(value = "/qp/route")
    public ResponseData<LlmIntentVO> intentDemo(@RequestParam("query") String query) {
        return ResponseData.success(qpRouteService.route(query));
    }

    @GetMapping(value = "/qp/parse")
    public ResponseData<IntentHandleResult> parseDemo(@RequestParam("sessionId") String sessionId,
                                                      @RequestParam("query") String query) {
        return ResponseData.success(demoParseService.parse(sessionId, query));
    }

    @DeleteMapping(value = "/qp/clear")
    public ResponseData<Void> clearChatHistory(@RequestParam("sessionId") String sessionId) {
        demoParseService.clearHistory(sessionId);
        return ResponseData.success();
    }
}
