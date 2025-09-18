package com.capgemini.rag.application.port.out;

public interface SendMessagePort {
    String sendMessage(String message, Long conversationId);
}
