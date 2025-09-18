package com.capgemini.rag.application.port.out;

import com.capgemini.rag.application.domain.model.Conversation;

public interface GetConversationPort {
    Conversation getConversation(Long id);
}
