package com.capgemini.rag.application.port.out;

import com.capgemini.rag.application.domain.model.ChatMessage;
import org.springframework.ai.document.Document;

import java.util.List;

/*
 * TODO: #7.3d Remove the code related to the custom implementation of context search
 */
/*
 * TODO: #6.4 Update sendMessage method to accept conversation id instead of List<ChatMessage>
 */
public interface SendMessagePort {
    String sendMessage(String message, List<Document> context, List<ChatMessage> history);
}
