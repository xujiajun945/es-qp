package com.xujiajun.qp.compose.manager;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
public class LlmQueryManager {

    private final ChatClient chatClient;

    public LlmQueryManager(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public <T> T query(String query, Resource prompts, Class<T> target) {
        return chatClient
                .prompt()
                .system(prompts)
                .user(user -> user
                        .text("请解析以下用户搜索词：{query}")
                        .param("query", query))
                .options(ChatOptions.builder()
                        .temperature(0.1d))
                .call()
                .entity(target);
    }

    public <T> T queryRewrite(String history, String query, Resource prompts, Class<T> target) {
        return chatClient
                .prompt()
                .system(prompts)
                .user(user -> user
                        .text("""
                        用户历史对话：{history}，
                        请将用户查询进行改写：{query}
                        """)
                        .param("history", history)
                        .param("query", query)
                )
                .options(ChatOptions.builder()
                        .temperature(0.1d))
                .call()
                .entity(target);
    }
}
