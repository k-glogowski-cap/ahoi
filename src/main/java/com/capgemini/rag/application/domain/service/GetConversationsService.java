package com.capgemini.rag.application.domain.service;

import com.capgemini.rag.application.domain.model.Conversation;
import com.capgemini.rag.application.port.in.GetConversationsUc;
import com.capgemini.rag.application.port.out.GetConversationsPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetConversationsService implements GetConversationsUc {

    private final GetConversationsPort getConversationsPort;

    @Override
    public List<Conversation> get() {
        return getConversationsPort.getConversations();
    }
}
