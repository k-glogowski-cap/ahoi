package com.capgemini.rag.adapter.out.splitter.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "application.splitter")
public record SplitterProperties(
        int windowSize,
        int windowOverlapping,
        int fixLengthChunkSize
) {
}
