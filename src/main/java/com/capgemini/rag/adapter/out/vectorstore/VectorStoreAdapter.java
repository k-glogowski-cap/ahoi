package com.capgemini.rag.adapter.out.vectorstore;

import com.capgemini.rag.adapter.out.vectorstore.config.VectorStoreProperties;
import com.capgemini.rag.application.port.out.DeleteFileChunksPort;
import com.capgemini.rag.application.port.out.GetContextPort;
import com.capgemini.rag.application.port.out.VectorizeFilePort;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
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
        /*
         * TODO: #1.5 Create PagePdfDocumentReader and configure pagesPerDocument setting
         * HINT: Convert input file to resource
         * HINT: Use PdfDocumentReaderConfig
         * HINT: https://docs.spring.io/spring-ai/reference/api/etl-pipeline.html#_example_6
         */


        /*
         * TODO: #1.6 Split file into chunks
         * HINT: Use TokenTextSplitter
         * HINT: Use TokenTextSplitter.apply()
         * HINT: https://docs.spring.io/spring-ai/reference/api/etl-pipeline.html#_usage
         */
        var split = new ArrayList<Document>();

        /*
         * TODO: #1.7 Insert chunks into vector database
         * HINT: Use VectorStore
         * HINT: Use VectorStore.add() or VectorStore.accept()
         * HINT: https://docs.spring.io/spring-ai/reference/api/vectordbs.html#_example_usage
         */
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
