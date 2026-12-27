package com.xujiajun.qp.compose.service.impl;

import com.xujiajun.qp.compose.service.DemoChatService;
import com.xujiajun.qp.model.dto.ChatMetaDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AbstractMessage;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

import java.util.Optional;

@Slf4j
@Service
public class DemoChatServiceImpl implements DemoChatService {

    private final ChatClient chatClient;

    public DemoChatServiceImpl(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("You are a helpful assistant.")
                .build();
    }

    @Override
    public String syncChat(String sysMsg, String userMessage) {
        return chatClient
                .prompt()
                .system(sysMsg)
                .user(userMessage)
                .call()
                .content();
    }

    @Override
    public Flux<String> streamChat(String sysMsg, String userMessage) {
        return chatClient
                .prompt()
                .system(sysMsg)
                .user(userMessage)
                .stream()
                .content()
                .subscribeOn(Schedulers.boundedElastic())
                .doOnNext(chunk -> log.debug("{}->{}", System.currentTimeMillis(), chunk));
    }

    @Override
    public ChatMetaDTO getChatMeta(String sysMsg, String userMessage) {
        ChatResponse chatResponse = chatClient
                .prompt()
                .system(sysMsg)
                .user(userMessage)
                .call()
                .chatResponse();
        if (chatResponse == null) {
            throw new RuntimeException("Chat response is null");
        }
        Usage usage = chatResponse.getMetadata().getUsage();
        String content = Optional.ofNullable(chatResponse.getResult())
                .map(Generation::getOutput)
                .map(AbstractMessage::getText)
                .orElse("");
        return new ChatMetaDTO(content, usage.getPromptTokens(), usage.getCompletionTokens(), usage.getTotalTokens());
    }
}
