package com.capgemini.rag.adapter.out.vectorstore.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "application.vectorstore")
public record VectorStoreProperties(
        Integer topK,
        Double similarityThreshold,
        Integer pagesPerChunk,
        String apiKey,
        String endpoint
) {
}
