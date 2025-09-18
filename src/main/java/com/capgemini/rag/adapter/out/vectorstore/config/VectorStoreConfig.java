package com.capgemini.rag.adapter.out.vectorstore.config;

import com.azure.ai.openai.OpenAIClientBuilder;
import org.springframework.ai.azure.openai.AzureOpenAiEmbeddingModel;
import org.springframework.ai.azure.openai.AzureOpenAiEmbeddingOptions;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VectorStoreConfig {


    @Bean
    public EmbeddingModel embeddingModel(EmbeddingsProperties embeddingsProperties) {

        /*
         * TODO: #1.1 Configure credentials and endpoint.
         * HINT: use AzureKeyCredentials
         */
        var openAIClient = new OpenAIClientBuilder()
                .buildClient();

        /*
         * TODO: #1.2 Configure deployment name
         */
        var options = AzureOpenAiEmbeddingOptions.builder()
                .build();
        /*
         * TODO: #1.3 Create AzureOpenAiEmbeddingModel using openAIClient and options created above.
         * HINT: use MetadataMode.EMBED
         */
        return new AzureOpenAiEmbeddingModel(null, null, null);
    }

    @Bean
    public VectorStore vectorStore(EmbeddingModel embeddingModel) {
        /*
         * TODO: #1.4 Build SimpleVectorStore and assign embedding model to it.
         */
        return SimpleVectorStore
                .builder(null)
                .build();
    }
}
