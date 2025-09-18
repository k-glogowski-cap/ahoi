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
        /*
         * TODO: #2.3a Test the different values of pagesPerDocument
         */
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
    /*
     * TODO: #2.3a Test the different values of topK and similarityThreshold
     */
    @Override
    public List<Document> getContext(String message) {
        /*
         * TODO: #2.1 Create SearchRequest and set the following properties query, topK, similarityThreshold
         * HINT: Use SearchRequest
         * HINT: https://docs.spring.io/spring-ai/reference/api/vectordbs.html#api-overview
         */

        /*
         * TODO: #2.2 Perform similarity search using vector store and search request
         * HINT: Use SearchRequest
         * HINT: https://docs.spring.io/spring-ai/reference/api/vectordbs.html#api-overview
         */
        return List.of();
    }
}
