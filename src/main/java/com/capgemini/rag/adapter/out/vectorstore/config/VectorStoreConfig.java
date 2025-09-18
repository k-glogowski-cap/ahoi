package com.capgemini.rag.adapter.out.vectorstore.config;

import com.azure.ai.openai.OpenAIClientBuilder;
import com.azure.core.credential.AzureKeyCredential;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.message.BasicHeader;
import org.elasticsearch.client.RestClient;
import org.springframework.ai.azure.openai.AzureOpenAiEmbeddingModel;
import org.springframework.ai.azure.openai.AzureOpenAiEmbeddingOptions;
import org.springframework.ai.document.MetadataMode;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VectorStoreConfig {

    @Bean
    public EmbeddingModel embeddingModel(EmbeddingsProperties embeddingsProperties) {
        var openAIClient = new OpenAIClientBuilder()
                .credential(new AzureKeyCredential(embeddingsProperties.apiKey()))
                .endpoint(embeddingsProperties.endpoint())
                .buildClient();

        var options = AzureOpenAiEmbeddingOptions.builder()
                .deploymentName(embeddingsProperties.deploymentName())
                .build();

        return new AzureOpenAiEmbeddingModel(openAIClient, MetadataMode.EMBED, options);
    }

    @Bean
    public RestClient elasticsearchRestClient(VectorStoreProperties vectorStoreProperties) {
        var defaultHeaders = new Header[]{
                new BasicHeader("Authorization", "ApiKey " + vectorStoreProperties.apiKey())
        };

        return RestClient.builder(HttpHost.create(vectorStoreProperties.endpoint()))
                .setDefaultHeaders(defaultHeaders)
                .build();
    }
}
