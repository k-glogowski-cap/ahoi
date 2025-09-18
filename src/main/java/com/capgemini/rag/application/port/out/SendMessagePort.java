package com.capgemini.rag.application.port.out;

import org.springframework.ai.document.Document;

import java.util.List;

/*
 * TODO: #7.3d Remove the code related to the custom implementation of context search
 */
public interface SendMessagePort {
    String sendMessage(String message, List<Document> context, Long conversationId);
}
