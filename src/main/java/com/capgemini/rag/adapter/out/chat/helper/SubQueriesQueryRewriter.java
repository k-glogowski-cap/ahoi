package com.capgemini.rag.adapter.out.chat.helper;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubQueriesQueryRewriter implements QueryRewriter {

    private final ChatClient chatClient;

    public SubQueriesQueryRewriter(@Qualifier("SubQueriesRewriterChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public List<String> rewrite(String query) {
        var results = chatClient.prompt().user(query).call().entity(RewritingResults.class);
        return results.rewrittenQueries();
    }
}
