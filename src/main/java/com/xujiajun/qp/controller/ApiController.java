package com.xujiajun.qp.controller;

import com.xujiajun.qp.compose.service.DemoChatService;
import com.xujiajun.qp.compose.service.DemoSearchService;
import com.xujiajun.qp.model.ResponseData;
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

    public ApiController(DemoChatService demoChatService,
                         DemoSearchService demoSearchService) {
        this.demoChatService = demoChatService;
        this.demoSearchService = demoSearchService;
    }

    @GetMapping(value = "/chat/sync")
    public ResponseData syncChatDemo(@RequestParam("message") String message) {
        String res = demoChatService.syncChat("电商智能导购助手", message);
        return ResponseData.success(res);
    }

    @GetMapping(value = "/chat/meta")
    public ResponseData syncChatData(@RequestParam("message") String message) {
        return ResponseData.success(demoChatService.getChatMeta("电商智能导购助手", message));
    }

    @GetMapping(value = "/chat/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamChatDemo(@RequestParam("message") String message) {
        return demoChatService.streamChat("电商智能导购助手", message);
    }

    @GetMapping(value = "/chat/extract")
    public ResponseData extractDemo(@RequestParam("query") String query) {
        return ResponseData.success(demoSearchService.extract(query));
    }
}
