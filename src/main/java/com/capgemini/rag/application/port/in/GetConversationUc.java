package com.capgemini.rag.application.port.in;

import com.capgemini.rag.application.domain.model.Conversation;

public interface GetConversationUc {
    Conversation get(Long id);
}
