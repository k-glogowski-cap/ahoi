package com.capgemini.rag.adapter.out.vectorstore;

import com.capgemini.rag.application.port.out.DeleteFileChunksPort;
import com.capgemini.rag.application.port.out.VectorizeFilePort;
import com.capgemini.rag.common.client.vectorstore.VectorStoreClient;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class VectorStoreAdapter implements VectorizeFilePort, DeleteFileChunksPort {

    private final VectorStoreClient vectorStoreClient;

    @Override
    public List<String> vectorize(List<Document> documents) {
        this.vectorStoreClient.accept(documents);
        return documents.stream().map(Document::getId).toList();
    }

    @Override
    public void deleteFileChunks(String fileName) {
        var filterExpression = new Filter.Expression(Filter.ExpressionType.EQ, new Filter.Key("file_name"), new Filter.Value(fileName));
        vectorStoreClient.delete(filterExpression);
    }
}
