package com.capgemini.rag.adapter.out.vectorstore;

import com.capgemini.rag.application.port.out.DeleteFileChunksPort;
import com.capgemini.rag.application.port.out.VectorizeFilePort;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class VectorStoreAdapter implements VectorizeFilePort, DeleteFileChunksPort {

    private final VectorStore vectorStore;

    @Override
    public List<String> vectorize(List<Document> documents) {
        this.vectorStore.accept(documents);
        return documents.stream().map(Document::getId).toList();
    }

    @Override
    public void deleteFileChunks(String fileName) {
        var filterExpression = new Filter.Expression(Filter.ExpressionType.EQ, new Filter.Key("file_name"), new Filter.Value(fileName));
        vectorStore.delete(filterExpression);
    }
}
