package com.capgemini.rag.adapter.out.splitter.helper;

import com.capgemini.rag.adapter.out.splitter.config.SplitterProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.document.DocumentTransformer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SlidingWindowTextSplitter implements DocumentTransformer {

    private final SentenceTextSplitter sentenceTextSplitter;
    private final SplitterProperties splitterProperties;

    @Override
    public List<Document> apply(List<Document> documents) {
        var sentences = sentenceTextSplitter.apply(documents);
        var windows = chunkWithOverlap(sentences, splitterProperties.windowSize(), splitterProperties.windowOverlapping());
        var chunks = windows.stream().map(this::mergeWindow).toList();
        return chunks;
    }


    private List<List<Document>> chunkWithOverlap(List<Document> list, int chunkSize, int overlapSize) {
        var chunks = new ArrayList<List<Document>>();

        if (chunkSize <= 0 || overlapSize < 0 || overlapSize >= chunkSize) {
            throw new IllegalArgumentException("Invalid chunk or overlap size");
        }

        for (int i = 0; i < list.size(); i += (chunkSize - overlapSize)) {
            int end = Math.min(i + chunkSize, list.size());
            chunks.add(new ArrayList<>(list.subList(i, end)));
        }

        return chunks;
    }

    private Document mergeWindow(List<Document> window) {
        var text = new StringBuilder();
        window.forEach(document -> {
            text.append(document.getText());
            text.append("\n");
        });
        var windowStart = window.getFirst();
        var document = new Document(text.toString(), windowStart.getMetadata());
        document.setContentFormatter(windowStart.getContentFormatter());
        return document;
    }

}
