package com.capgemini.rag.application.domain.service;

import com.capgemini.rag.application.domain.model.Conversation;
import com.capgemini.rag.application.port.in.CreateConversationUc;
import com.capgemini.rag.application.port.out.SaveConversationPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateConversationService implements CreateConversationUc {

    private final SaveConversationPort saveConversationPort;

    @Override
    public Conversation create(String title) {
        var conversation = Conversation.builder().title(title).build();
        return saveConversationPort.saveConversation(conversation);
    }
}
