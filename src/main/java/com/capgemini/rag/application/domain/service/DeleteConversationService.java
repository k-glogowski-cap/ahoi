package com.capgemini.rag.application.domain.service;

import com.capgemini.rag.application.port.in.DeleteConversationUc;
import com.capgemini.rag.application.port.out.DeleteConversationPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteConversationService implements DeleteConversationUc {

    private final DeleteConversationPort deleteConversationPort;

    @Override
    public void delete(Long id) {
        deleteConversationPort.deleteConversation(id);
    }
}
