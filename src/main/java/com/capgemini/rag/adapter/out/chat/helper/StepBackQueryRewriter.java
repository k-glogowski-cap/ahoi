package com.capgemini.rag.adapter.out.chat.helper;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StepBackQueryRewriter implements QueryRewriter {

    private final ChatClient chatClient;

    public StepBackQueryRewriter(@Qualifier("StepBackRewriterChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public List<String> rewrite(String query) {
        var rewrittenQuery = chatClient.prompt().user(query).call().content();
        return List.of(rewrittenQuery);
    }
}
