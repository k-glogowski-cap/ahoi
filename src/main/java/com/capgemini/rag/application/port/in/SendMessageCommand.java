package com.capgemini.rag.application.port.in;

public record SendMessageCommand(Long conversationId, String message) {
}
