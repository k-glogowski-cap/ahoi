package com.capgemini.rag.application.domain.service;

import com.capgemini.rag.application.domain.model.Conversation;
import com.capgemini.rag.application.port.in.GetConversationUc;
import com.capgemini.rag.application.port.out.GetConversationPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetConversationService implements GetConversationUc {

    private final GetConversationPort getConversationPort;

    @Override
    public Conversation get(Long id) {
        return getConversationPort.getConversation(id);
    }
}
