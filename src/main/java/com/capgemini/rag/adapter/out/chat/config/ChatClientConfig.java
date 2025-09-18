package com.capgemini.rag.adapter.out.chat.config;

import com.azure.ai.openai.OpenAIClientBuilder;
import com.azure.core.credential.AzureKeyCredential;
import com.capgemini.rag.adapter.out.vectorstore.config.VectorStoreProperties;
import org.springframework.ai.azure.openai.AzureOpenAiChatModel;
import org.springframework.ai.azure.openai.AzureOpenAiChatOptions;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    private final String SYSTEM_PROMPT = """
            You are to act as a reasonable chatbot that provides clear
            and specific answers to questions related to the uploaded files.
            """;

    @Bean
    public ChatModel chatModel(ChatProperties chatProperties) {
        var openAIClientBuilder = new OpenAIClientBuilder()
                .credential(new AzureKeyCredential(chatProperties.apiKey()))
                .endpoint(chatProperties.endpoint());

        var openAIChatOptions = AzureOpenAiChatOptions.builder()
                .deploymentName(chatProperties.deploymentName())
                .temperature(chatProperties.temperature())
                .maxTokens(chatProperties.maxTokens())
                .topP(chatProperties.topP())
                .build();

        var chatModel = AzureOpenAiChatModel.builder()
                .openAIClientBuilder(openAIClientBuilder)
                .defaultOptions(openAIChatOptions)
                .build();

        return chatModel;
    }

    @Bean
    public ChatClient chatClient(ChatModel chatModel,
                                 ChatProperties chatProperties,
                                 VectorStore vectorStore,
                                 VectorStoreProperties vectorStoreProperties) {
        /*
         * TODO: #7.2 Configure chatClient to use QuestionAnswerAdvisor
         */
        var chatClient = ChatClient.builder(chatModel)
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(buildMessageChatMemoryAdvisor(chatProperties))
                .build();

        return chatClient;
    }

    private MessageChatMemoryAdvisor buildMessageChatMemoryAdvisor(ChatProperties chatProperties) {
        var chatMemory = MessageWindowChatMemory.builder()
                .maxMessages(chatProperties.memorySize())
                .build();
        var advisor = MessageChatMemoryAdvisor
                .builder(chatMemory)
                .build();
        return advisor;
    }

    /*
     * TODO: #7.4 Use the prompt template prepared in Task 5 and check how it performs in comparison to the default one
     *  (see com.capgemini.rag.adapter.out.chat.ChatAdapter.PROMPT_TEMPLATE)
     * HINT: https://docs.spring.io/spring-ai/reference/api/retrieval-augmented-generation.html#_questionansweradvisor
     */
    /*
     * TODO: #7.1 Build QuestionAnswerAdvisor use default prompt template
     *  Use the same SearchRequest as imlpemented in Task 2 (see com.capgemini.rag.adapter.out.vectorstore.VectorStoreAdapter.getContext)
     * HINT https://docs.spring.io/spring-ai/reference/api/retrieval-augmented-generation.html#_questionansweradvisor
     */
    private QuestionAnswerAdvisor buildQuestionAnswerAdvisor(VectorStore vectorStore,
                                                             VectorStoreProperties vectorStoreProperties) {
        return null;
    }
}
