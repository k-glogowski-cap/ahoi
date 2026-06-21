package com.capgemini.rag.common.client.vectorstore;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.Retriever;
import co.elastic.clients.elasticsearch.core.SearchRequest;
import co.elastic.clients.elasticsearch.core.search.Hit;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.model.EmbeddingUtils;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class VectorStoreClient {

    private final EmbeddingModel embeddingModel;
    private final VectorStore vectorStore;
    private final VectorStoreProperties vectorStoreProperties;
    private final ElasticsearchClient elasticsearchClient;

    public void accept(List<Document> documents) {
        vectorStore.accept(documents);
    }

    public void add(List<Document> documents) {
        vectorStore.add(documents);
    }

    public void delete(List<String> idList) {
        vectorStore.delete(idList);
    }

    public void delete(Filter.Expression filterExpression) {
        vectorStore.delete(filterExpression);
    }

    @SneakyThrows
    public List<Document> similaritySearch(String query) {

        var queryEmbedding = embeddingModel.embed(query);
        var topK = vectorStoreProperties.topK();

        var response = elasticsearchClient.search(b -> b
                        .index(vectorStoreProperties.indexName())
                        .knn(knn -> knn
                                .field("embedding")
                                .queryVector(EmbeddingUtils.toList(queryEmbedding))
                                .k(topK)
                                .numCandidates(topK * 2)
                                .similarity(vectorStoreProperties.similarityThreshold())
                        ),
                Document.class
        );

        var hits = response.hits().hits().stream()
                .filter(hit -> Objects.nonNull(hit.score()))
                .filter(hit -> hit.score() > vectorStoreProperties.similarityThreshold()).toList();

        return mapHitsToDocuments(hits);
    }

    @SneakyThrows
    public List<Document> keywordSearch(String query) {
        var response = elasticsearchClient.search(s -> s
                        .index(vectorStoreProperties.indexName())
                        .query(q -> q.match(m -> m.field("content").query(query)))
                        .size(vectorStoreProperties.topK()),
                Document.class
        );

        return mapHitsToDocuments(response.hits().hits());
    }

    @SneakyThrows
    public List<Document> hybridSearch(String query) {
        var queryEmbedding = embeddingModel.embed(query);
        var topK = vectorStoreProperties.topK();
        var rankConstant = 60;

        // BM25 retriever
        var keywordsRetriever = Retriever.of(ret -> ret
                .standard(std -> std.query(q -> q.match(m -> m.field("content").query(query)))
                ));

        var semanticRetriever = Retriever.of(ret -> ret
                .knn(knn -> knn
                        .field("embedding")
                        .queryVector(EmbeddingUtils.toList(queryEmbedding))
                        .k(topK)
                        .similarity(vectorStoreProperties.similarityThreshold())
                        .numCandidates(topK * 2)
                )
        );

        var searchRequest = SearchRequest.of(s -> s
                .index("ahoi")
                .retriever(r -> r
                        .rrf(rrf -> rrf
                                .rankWindowSize(topK * 2)
                                .rankConstant(rankConstant)
                                .retrievers(
                                        keywordsRetriever,
                                        semanticRetriever
                                )
                        )
                )
                .size(topK)
        );

        var response = elasticsearchClient.search(searchRequest, Document.class);

        return mapHitsToDocuments(response.hits().hits());
    }

    private List<Document> mapHitsToDocuments(List<Hit<Document>> hits) {
        return hits.stream()
                .filter(hit -> Objects.nonNull(hit.source()))
                .map(hit -> hit.source().mutate().score(hit.score()).build())
                .toList();
    }
}
