package com.xujiajun.qp.compose.service.impl;

import com.xujiajun.qp.compose.service.DemoSearchService;
import com.xujiajun.qp.model.ProductExtractResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class DemoSearchServiceImpl implements DemoSearchService {

    private final ChatClient chatClient;

    public DemoSearchServiceImpl(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @Value("classpath:prompts/product-extract-system.st")
    private Resource systemPrompt;

    @Override
    public ProductExtractResult extract(String query) {
        try {
            return chatClient
                    .prompt()
                    .system(systemPrompt)
                    .user(user -> user
                            .text("请解析以下用户搜索词：{query}")
                            .param("query", query))
                    .options(ChatOptions.builder()
                            .temperature(0.1d))
                    .call()
                    .entity(ProductExtractResult.class);
        } catch (Exception e) {
            log.warn("大模型调用异常！query={}", query, e);
            return ProductExtractResult.empty();
        }
    }
}
