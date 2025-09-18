package com.capgemini.rag.adapter.out.chat.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "application.chat")
public record ChatProperties(
        String endpoint,
        String apiKey,
        String deploymentName,
        Double temperature,
        Double topP,
        Integer maxTokens,
        Integer memorySize
) {
}
