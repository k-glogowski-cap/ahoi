package com.capgemini.rag.application.port.out;

import com.capgemini.rag.application.domain.model.Conversation;

import java.util.List;

public interface GetConversationsPort {
    List<Conversation> getConversations();
}
