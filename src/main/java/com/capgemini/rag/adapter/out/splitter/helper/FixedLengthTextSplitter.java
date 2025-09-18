package com.capgemini.rag.adapter.out.splitter.helper;

import com.capgemini.rag.adapter.out.splitter.config.SplitterProperties;
import org.springframework.ai.document.Document;
import org.springframework.ai.document.DocumentTransformer;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FixedLengthTextSplitter implements DocumentTransformer {

    private final TokenTextSplitter tokenTextSplitter;
    private final SplitterProperties splitterProperties;

    public FixedLengthTextSplitter(SplitterProperties splitterProperties) {
        this.splitterProperties = splitterProperties;
        this.tokenTextSplitter = TokenTextSplitter.builder()
                .withChunkSize(splitterProperties.fixLengthChunkSize())
                .build();
    }

    @Override
    public List<Document> apply(List<Document> documents) {
        return tokenTextSplitter.apply(documents);
    }
}
