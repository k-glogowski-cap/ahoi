package com.capgemini.rag.common.client.vectorstore;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "application.embeddings")
public record EmbeddingsProperties(
        String endpoint,
        String apiKey,
        String deploymentName
) {
}
