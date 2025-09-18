package com.capgemini.rag.application.port.out;

import com.capgemini.rag.application.domain.model.Conversation;

public interface SaveConversationPort {
    Conversation saveConversation(Conversation conversation);
}
