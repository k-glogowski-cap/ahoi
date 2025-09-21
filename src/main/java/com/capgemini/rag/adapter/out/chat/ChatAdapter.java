package com.capgemini.rag.adapter.out.chat;

import com.azure.core.exception.HttpResponseException;
import com.capgemini.rag.application.port.out.SendMessagePort;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class ChatAdapter implements SendMessagePort {

    private final ChatClient chatClient;

    @Override
    public String sendMessage(String message, Long conversationId) {
        try {
            var response = chatClient.prompt()
                    .user(message)
                    .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                    .call()
                    .content();
            return response;
        } catch (HttpResponseException e) {
            return "I cannot answer you question";
        }
    }
}
