package com.capgemini.rag.adapter.out.splitter.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SplitterConfiguration {

    @Bean(name = "SplitterChatClient")
    public ChatClient chatClient(ChatModel chatModel) {
        var chatClient = ChatClient.builder(chatModel)
                .build();

        return chatClient;
    }
}
