package com.capgemini.rag.adapter.out.chat.helper;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZeroShotQueryRewriter implements QueryRewriter {

    private final ChatClient chatClient;

    public ZeroShotQueryRewriter(@Qualifier("ZeroshotRewriterChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public List<String> rewrite(String query) {
        var results = chatClient.prompt().user(query).call().entity(RewritingResults.class);
        return results.rewrittenQueries();
    }
}
