package com.capgemini.rag.adapter.out.splitter.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "application.text-reader")
public record TextReaderProperties(int pagesPerChunk) {
}
