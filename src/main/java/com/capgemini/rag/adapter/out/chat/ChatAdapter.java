package com.capgemini.rag.adapter.out.chat;

import com.capgemini.rag.adapter.out.chat.config.ChatProperties;
import com.capgemini.rag.application.domain.model.ChatMessage;
import com.capgemini.rag.application.port.out.SendMessagePort;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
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
        /*
         * TODO: #4.5 Test different values of ChatProperties.memorySize and its impact on the conversation with LLM
         */
        /*
         * TODO: #4.4 Use ChatProperties.memorySize to limit messages sent to LLM as a conversation history
         */
        /*
         * TODO: #4.3 Test the impact of adding history to the request to LLM
         * HINT: use ChatClientRequestSpec.messages()
         */
        /*
         * TODO: #4.2 Add historical messages to the request to LLM
         * HINT: use ChatClientRequestSpec.messages()
         */
        /*
         * TODO: #3.4 Send user message to LLM and collect the answer
         * HINT: use ChatClient.prompt()
         * HINT: https://docs.spring.io/spring-ai/reference/api/chatclient.html#_chatclient_responses
         */
        return context.stream()
                .map(Document::toString)
                .collect(Collectors.joining("\n\n\n++++++++++++++++++++++++++++++++++++++++++\n\n\n"));
    }

    /*
     * TODO: #4.1 Map List<ChatMessage> to List<Message>
     * HINT: use UserMessage and AssistantMessage
     */
    private List<Message> toAiMessages(List<ChatMessage> chatMessage) {
        return null;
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
