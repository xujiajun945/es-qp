package com.xujiajun.qp.compose.service;

import com.xujiajun.qp.model.dto.ChatMetaDTO;
import reactor.core.publisher.Flux;

public interface DemoChatService {

    String syncChat(String sysMsg, String userMessage);

    Flux<String> streamChat(String sysMsg, String userMessage);

    ChatMetaDTO getChatMeta(String sysMsg, String userMessage);
}
