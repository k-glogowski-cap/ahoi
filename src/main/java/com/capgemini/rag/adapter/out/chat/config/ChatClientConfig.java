package com.capgemini.rag.adapter.out.chat.config;

import com.azure.ai.openai.OpenAIClientBuilder;
import com.capgemini.rag.adapter.out.vectorstore.config.VectorStoreProperties;
import org.springframework.ai.azure.openai.AzureOpenAiChatModel;
import org.springframework.ai.azure.openai.AzureOpenAiChatOptions;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {
    /*
     * TODO: #3.6 Prepare system prompt
     * HINT: https://weam.ai/blog/prompts/best-system-prompts-for-chatgpt/#:~:text=Writing%20System%20Prompts
     */
    private final String SYSTEM_PROMPT = """
            """;

    @Bean
    public ChatModel chatModel(ChatProperties chatProperties) {
        /*
         * TODO: #3.1 Configure credentials and endpoint.
         * HINT: use AzureKeyCredentials
         */
        var openAIClientBuilder = new OpenAIClientBuilder();


        /*
         * TODO: #3.5 Test the impact of different values of temperature and topP
         *  and their impact on the LLM responses
         */
        /*
         * TODO: #3.2 Configure deploymentName, temperature, maxTokens, topP
         */
        var openAIChatOptions = AzureOpenAiChatOptions.builder()
                .build();

        /*
         * TODO: #3.3 Configure defaultOptions
         */
        var chatModel = AzureOpenAiChatModel.builder()
                .openAIClientBuilder(openAIClientBuilder)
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
        /*
         * TODO: #6.2 Configure chatClient to use MessageChatMemoryAdvisor
         */
        /*
         * TODO: #3.7 Configure default system prompt
         */
        var chatClient = ChatClient.builder(chatModel)
                .build();

        return chatClient;
    }

    /*
     * TODO: #6.1 Build MessageChatMemoryAdvisor and limit max mesages using ChatProperties.memorySize
     * HINT use MessageWindowChatMemory as ChatMemory
     * HINT https://docs.spring.io/spring-ai/reference/api/chat-memory.html#_memory_in_chat_client
     */
    private MessageChatMemoryAdvisor buildMessageChatMemoryAdvisor(ChatProperties chatProperties) {
        return null;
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
