package com.capgemini.rag.adapter.out.splitter.helper;

import org.springframework.ai.document.ContentFormatter;
import org.springframework.ai.document.Document;
import org.springframework.ai.document.DocumentTransformer;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public abstract class TextSplitter implements DocumentTransformer {

    protected abstract List<String> splitIntoChunks(String text);

    @Override
    public List<Document> apply(List<Document> documents) {
        var texts = new ArrayList<String>();
        var formatters = new ArrayList<ContentFormatter>();
        var metadataList = new ArrayList<Map<String, Object>>();

        documents.forEach(doc -> {
            texts.add(doc.getText());
            metadataList.add(doc.getMetadata());
            formatters.add(doc.getContentFormatter());
        });

        return doSplitDocuments(texts, formatters, metadataList);
    }


    protected List<Document> doSplitDocuments(List<String> texts, List<ContentFormatter> formatters,
                                              List<Map<String, Object>> metadataList) {
        var documents = new ArrayList<Document>();

        for (var i = 0; i < texts.size(); i++) {
            var chunks = splitIntoChunks(texts.get(i));
            var metadata = metadataList.get(i);
            var formatter = formatters.get(i);
            chunks.forEach((chunk) -> {
                var document = new Document(chunk, metadata);
                document.setContentFormatter(formatter);
                documents.add(document);
            });
        }
        return documents;
    }
}
