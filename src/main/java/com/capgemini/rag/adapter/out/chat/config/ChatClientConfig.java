package com.capgemini.rag.adapter.out.chat.config;

import com.azure.ai.openai.OpenAIClientBuilder;
import com.azure.core.credential.AzureKeyCredential;
import com.capgemini.rag.adapter.out.chat.helper.HydeQueryRewriter;
import com.capgemini.rag.adapter.out.chat.helper.QueryRewriter;
import com.capgemini.rag.common.client.reranker.RerankerClient;
import com.capgemini.rag.common.client.vectorstore.VectorStoreClient;
import org.springframework.ai.azure.openai.AzureOpenAiChatModel;
import org.springframework.ai.azure.openai.AzureOpenAiChatOptions;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Objects;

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
                                 VectorStoreClient vectorStoreClient,
                                 RerankerClient rerankerClient,
                                 // ZeroShotQueryRewriter queryRewriter
                                 // SubQueriesQueryRewriter queryRewriter
                                 // StepBackQueryRewriter queryRewriter
                                 HydeQueryRewriter queryRewriter
    ) {
        var chatClient = ChatClient.builder(chatModel)
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(
                        buildMessageChatMemoryAdvisor(chatProperties),
                        buildQuestionAnswerAdvisor(vectorStoreClient, rerankerClient, queryRewriter)
                )
                .build();

        return chatClient;
    }

    @Bean(name = "ZeroshotRewriterChatClient")
    public ChatClient zeroshotRewritterChatClient(ChatModel chatModel) {
        var chatClient = ChatClient.builder(chatModel)
                .defaultSystem("""
                        You are a helpful assistant that generates multiple search queries based on a single input query.
                        Perform query expansion. If there are multiple common ways of phrasing a user question or common synonyms for key words in the question, make sure to return multiple versions of the query with the different phrasings.
                        If there are acronyms or words you are not familiar with, do not try to rephrase them.
                        Return 3 different versions of the question.
                        """)
                .build();

        return chatClient;
    }

    @Bean(name = "SubQueriesRewriterChatClient")
    public ChatClient subQueriesRewriterChatClient(ChatModel chatModel) {
        var chatClient = ChatClient.builder(chatModel)
                .defaultSystem("""
                        You are a helpful assistant that generates search queries based on a single input query.
                        Perform query decomposition. Given a user question, break it down into distinct sub questions that you need to answer in order to answer the original question.
                        If there are acronyms or words you are not familiar with, do not try to rephrase them.
                        """)
                .build();

        return chatClient;
    }

    @Bean(name = "StepBackRewriterChatClient")
    public ChatClient stepBackRewriterChatClient(ChatModel chatModel) {
        var chatClient = ChatClient.builder(chatModel)
                .defaultSystem("""
                        You are an expert at taking a specific question and extracting a more generic question that gets at the underlying principles needed to answer the specific question.
                        Given a specific user question, write more generic question that needs to be answered in order to answer the specific question.
                        If you don't recognize a word or acronym, do not try to rewrite it.
                        Write concise questions.
                        """)
                .build();

        return chatClient;
    }

    @Bean(name = "HydeRewriterChatClient")
    public ChatClient hydeRewriterChatClient(ChatModel chatModel) {
        var chatClient = ChatClient.builder(chatModel)
                .defaultSystem("""
                        You are an expert at using a question to generate a document useful for answering the question.
                        Given a question, generate a paragraph of text that answers the question.
                        """)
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

    private QuestionAnswerAdvisor buildQuestionAnswerAdvisor(VectorStoreClient vectorStoreClient,
                                                             RerankerClient rerankerClient,
                                                             QueryRewriter queryRewriter) {
        var request = SearchRequest.builder().build();

        var customVectorStore = new VectorStore() {

            @Override
            public void add(List<Document> documents) {
                vectorStoreClient.add(documents);
            }

            @Override
            public void delete(List<String> idList) {
                vectorStoreClient.delete(idList);
            }

            @Override
            public void delete(Filter.Expression filterExpression) {
                vectorStoreClient.delete(filterExpression);
            }

            @Override
            public List<Document> similaritySearch(SearchRequest request) {
                var rewrittenQueries = queryRewriter.rewrite(request.getQuery());
                var context = rewrittenQueries.stream()
//                        .map(vectorStoreClient::similaritySearch)
//                        .map(vectorStoreClient::keywordSearch)
                        .map(vectorStoreClient::hybridSearch)
                        .filter(Objects::nonNull)
                        .flatMap(List::stream)
                        .toList();
                var rerankedContext = rerankerClient.rerank(request.getQuery(), context);
                return rerankedContext;
            }
        };

        var advisor = QuestionAnswerAdvisor.builder(customVectorStore)
                .searchRequest(request)
                .build();

        return advisor;
    }
}
