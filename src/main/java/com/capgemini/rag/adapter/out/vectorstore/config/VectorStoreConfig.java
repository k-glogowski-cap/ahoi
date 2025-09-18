package com.capgemini.rag.adapter.out.vectorstore.config;

import com.azure.ai.openai.OpenAIClientBuilder;
import com.azure.core.credential.AzureKeyCredential;
import org.springframework.ai.azure.openai.AzureOpenAiEmbeddingModel;
import org.springframework.ai.azure.openai.AzureOpenAiEmbeddingOptions;
import org.springframework.ai.document.MetadataMode;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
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
    public VectorStore vectorStore(EmbeddingModel embeddingModel) {
        return SimpleVectorStore
                .builder(embeddingModel)
                .build();
    }
}
