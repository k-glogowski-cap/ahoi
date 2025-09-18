package com.capgemini.rag.adapter.out.vectorstore;

import com.capgemini.rag.adapter.out.vectorstore.config.VectorStoreProperties;
import com.capgemini.rag.application.port.out.DeleteFileChunksPort;
import com.capgemini.rag.application.port.out.GetContextPort;
import com.capgemini.rag.application.port.out.VectorizeFilePort;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
@RequiredArgsConstructor
public class VectorStoreAdapter implements VectorizeFilePort, GetContextPort, DeleteFileChunksPort {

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

    /*
     * TODO: #8.1 Delete chunks with given ids
     * HINT use VectorStore.delete
     */
    @Override
    public void deleteFileChunks(List<String> ids) {
    }

    /*
     * TODO: #7.3a Remove the code related to the custom implementation of context search
     */
    @Override
    public List<Document> getContext(String message) {
        var request = SearchRequest.builder()
                .query(message)
                .topK(vectorStoreProperties.topK())
                .similarityThreshold(vectorStoreProperties.similarityThreshold())
                .build();

        return vectorStore.similaritySearch(request);
    }
}
