package com.capgemini.rag.adapter.out.chat;

import com.capgemini.rag.application.port.out.SendMessagePort;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
@RequiredArgsConstructor
public class ChatAdapter implements SendMessagePort {
    private static final String PROMPT_TEMPLATE = """
            {query}
            
            Context information is below, surrounded by ---------------------
            
            ---------------------
            {question_answer_context}
            ---------------------
            
            Given the context and provided history information and not prior knowledge,
            reply to the user comment. If the answer is not in the context, inform
            the user that you can't answer the question.
            """;

    private final ChatClient chatClient;

    @Override
    public String sendMessage(String message, List<Document> context, Long conversationId) {
        var prompt = this.createPrompt(message, context);
        var response = chatClient.prompt()
                .user(prompt)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();
        return response;
    }

    private String createPrompt(String message, List<Document> context) {
        var promptTemplate = new PromptTemplate(PROMPT_TEMPLATE);
        promptTemplate.add("query", message);
        promptTemplate.add("question_answer_context", context);
        return promptTemplate.render();
    }
}
