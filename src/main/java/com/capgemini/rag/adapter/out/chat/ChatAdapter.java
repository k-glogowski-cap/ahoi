package com.capgemini.rag.adapter.out.chat;

import com.capgemini.rag.adapter.out.chat.config.ChatProperties;
import com.capgemini.rag.application.domain.model.ChatMessage;
import com.capgemini.rag.application.domain.model.Role;
import com.capgemini.rag.application.port.out.SendMessagePort;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;


@Component
@RequiredArgsConstructor
public class ChatAdapter implements SendMessagePort {
    private static final String PROMPT_TEMPLATE = """
            {query}
            
            Context information is below, surrounded by ---------------------
            
            ---------------------
            {question_answer_context}
            ---------------------
            
            Given the context and provided history information and not prior knowledge,
            reply to the user comment. If the answer is not in the context, inform
            the user that you can't answer the question.
            """;

    private final ChatClient chatClient;
    private final ChatProperties chatProperties;

    /*
     * TODO: #6.3 Remove the code responsible for explicitly providing history to the request to LLM
     */
    @Override
    public String sendMessage(String message, List<Document> context, List<ChatMessage> history) {
        /*
         * TODO: #6.5 Ensure that only messages from the conversation with given Id are used as conversation history
         * HINT: https://docs.spring.io/spring-ai/reference/api/chat-memory.html#_memory_in_chat_client
         */
        var prompt = this.createPrompt(message, context);
        var response = chatClient.prompt()
                .messages(toAiMessages(history, chatProperties.memorySize()))
                .user(prompt)
                .call()
                .content();
        return response;
    }

    private List<Message> toAiMessages(List<ChatMessage> chatMessage, int memorySize) {
        var history = memorySize >= chatMessage.size()
                ? chatMessage
                : chatMessage.subList(chatMessage.size() - memorySize, chatMessage.size());
        return history.stream().map(msg -> {
            if (Role.ASSISTANT.equals(msg.getRole())) {
                return new AssistantMessage(msg.getContent());
            } else {
                return new UserMessage(msg.getContent());
            }
        }).collect(Collectors.toList());
    }

    private String createPrompt(String message, List<Document> context) {
        var promptTemplate = new PromptTemplate(PROMPT_TEMPLATE);
        promptTemplate.add("query", message);
        promptTemplate.add("question_answer_context", context);
        return promptTemplate.render();
    }
}
