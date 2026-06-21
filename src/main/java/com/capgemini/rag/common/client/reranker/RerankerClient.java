package com.capgemini.rag.common.client.reranker;


import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import lombok.SneakyThrows;
import org.springframework.ai.document.Document;
import org.springframework.http.HttpHeaders;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RerankerClient {

    private final WebClient client;
    private final RerankerProperties rerankerProperties;


    public record RerankRequest(
            String query,
            List<String> documents,
            String model,
            Integer top_k,
            Boolean return_documents
    ) {
    }


    public record RerankItem(
            Integer index,
            Double relevance_score,
            String document
    ) {
    }


    public record RerankResponse(
            String object,
            List<RerankItem> data,
            String model
    ) {
    }


    @SneakyThrows
    public RerankerClient(RerankerProperties rerankerProperties) {
        var sslContext = SslContextBuilder.forClient().trustManager(InsecureTrustManagerFactory.INSTANCE).build();
        var httpClient = HttpClient.create()
                .secure(sslSpec -> sslSpec.sslContext(sslContext));

        this.client = WebClient.builder()
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .baseUrl(rerankerProperties.endpoint())
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + rerankerProperties.apiKey())
                .defaultHeader(HttpHeaders.CONTENT_TYPE, "application/json")
                .build();


        this.rerankerProperties = rerankerProperties;
    }


    public List<Document> rerank(String query, List<Document> docs) {
        var documentMap = docs.stream().collect(Collectors.toMap(Document::getText, doc -> doc, (d1, d2) -> d1));
        var req = new RerankRequest(query, documentMap.keySet().stream().toList(), rerankerProperties.model(), rerankerProperties.topK(), true);
        var resp = client.post()
                .uri("/v1/rerank")
                .bodyValue(req)
                .retrieve()
                .bodyToMono(RerankResponse.class).block();
        var rerankItems = resp.data();

        return rerankItems.stream().map(item -> {
                    var doc = documentMap.get(item.document());
                    return doc.mutate().score(item.relevance_score()).build();
                })
                .collect(Collectors.toList());
    }
}
