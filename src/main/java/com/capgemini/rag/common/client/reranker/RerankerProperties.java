package com.capgemini.rag.common.client.reranker;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "application.reranker")
public record RerankerProperties(
        String apiKey,
        String endpoint,
        String model,
        int topK
) {
}
