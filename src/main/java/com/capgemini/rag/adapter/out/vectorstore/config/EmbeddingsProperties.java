package com.capgemini.rag.adapter.out.vectorstore.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "application.embeddings")
public record EmbeddingsProperties(
        String endpoint,
        String apiKey,
        String deploymentName
) {
}
