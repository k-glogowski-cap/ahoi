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
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;


@Component
@RequiredArgsConstructor
public class ChatAdapter implements SendMessagePort {
    /*
     * TODO: #5.4 Test different variants of the prompt template
     */
    /*
     * TODO: #5.1 Prepare prompt template
     * HINT: https://docs.spring.io/spring-ai/reference/api/prompt.html#_prompttemplate
     */
    private static final String PROMPT_TEMPLATE = """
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
        /*
         * TODO: #5.3 Send prompt augmented with context instead of raw user message
         */
        var response = chatClient.prompt()
                .messages(toAiMessages(history, chatProperties.memorySize()))
                .user(message)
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

    /*
     * TODO: #5.2 Create prompt using:
     *  PROMPT_TEMPLATE
     *  user message
     *  context
     * HINT: https://docs.spring.io/spring-ai/reference/api/prompt.html#_prompttemplate
     */
    private String createPrompt(String message, List<Document> context) {
        return null;
    }
}
