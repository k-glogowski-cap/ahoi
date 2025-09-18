package com.capgemini.rag.adapter.out.vectorstore;

import com.capgemini.rag.adapter.out.vectorstore.config.VectorStoreProperties;
import com.capgemini.rag.application.port.out.DeleteFileChunksPort;
import com.capgemini.rag.application.port.out.VectorizeFilePort;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
@RequiredArgsConstructor
public class VectorStoreAdapter implements VectorizeFilePort, DeleteFileChunksPort {

    private final VectorStore vectorStore;
    private final VectorStoreProperties vectorStoreProperties;

    @Override
    public List<String> vectorize(MultipartFile file) {
        var pdfReader = new PagePdfDocumentReader(file.getResource(),
                PdfDocumentReaderConfig.builder()
                        .withPagesPerDocument(vectorStoreProperties.pagesPerChunk())
                        .build());

        var tokenTextSplitter = new TokenTextSplitter();
        var split = tokenTextSplitter.apply(pdfReader.get());
        this.vectorStore.accept(split);
        return split.stream().map(Document::getId).toList();
    }

    @Override
    public void deleteFileChunks(String fileName) {
        var filterExpression = new Filter.Expression(Filter.ExpressionType.EQ, new Filter.Key("file_name"), new Filter.Value(fileName));
        vectorStore.delete(filterExpression);
    }
}
