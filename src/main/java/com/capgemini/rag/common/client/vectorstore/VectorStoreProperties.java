package com.capgemini.rag.common.client.vectorstore;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "application.vectorstore")
public record VectorStoreProperties(
        int topK,
        float similarityThreshold,
        int pagesPerChunk,
        String apiKey,
        String endpoint,
        String indexName,
        int rankConstant
) {
}
