package com.capgemini.rag.application.port.in;

import com.capgemini.rag.application.domain.model.Conversation;

import java.util.List;

public interface GetConversationsUc {
    List<Conversation> get();
}
