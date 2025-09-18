package com.capgemini.rag.application.domain.service;

import com.capgemini.rag.application.domain.model.ChatMessage;
import com.capgemini.rag.application.domain.model.Role;
import com.capgemini.rag.application.port.in.SendMessageCommand;
import com.capgemini.rag.application.port.in.SendMessageUc;
import com.capgemini.rag.application.port.out.GetContextPort;
import com.capgemini.rag.application.port.out.GetConversationPort;
import com.capgemini.rag.application.port.out.SaveConversationPort;
import com.capgemini.rag.application.port.out.SendMessagePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class SendMessageService implements SendMessageUc {

    private final GetConversationPort getConversationPort;
    private final SaveConversationPort saveConversationPort;
    private final SendMessagePort sendMessagePort;
    private final GetContextPort getContextPort;

    /*
     * TODO: #7.3c Remove the code related to the custom implementation of context search
     */
    @Override
    public void send(SendMessageCommand command) {
        var conversation = getConversationPort.getConversation(command.conversationId());
        var context = getContextPort.getContext(command.message());
        var response = sendMessagePort.sendMessage(command.message(), context, conversation.getMessages());
        conversation.getMessages().addAll(List.of(
                        ChatMessage.builder()
                                .content(command.message())
                                .role(Role.USER)
                                .build(),
                        ChatMessage.builder()
                                .content(response)
                                .role(Role.ASSISTANT)
                                .build()
                )

        );
        saveConversationPort.saveConversation(conversation);
    }
}
