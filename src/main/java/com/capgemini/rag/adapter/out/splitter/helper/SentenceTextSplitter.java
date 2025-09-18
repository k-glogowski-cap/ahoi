package com.capgemini.rag.adapter.out.splitter.helper;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class SentenceTextSplitter extends TextSplitter {

    private static final String PROMPT_TEMPLATE = """
            Split the following text into individual sentences.\s
            Return each sentence in a new line.
            
            Text:
            {text}
            """;

    private final ChatClient chatClient;

    public SentenceTextSplitter(@Qualifier("SplitterChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    protected List<String> splitIntoChunks(String text) {
        var response = chatClient.prompt(createPrompt(text))
                .call()
                .content();
        var resp = response == null ? "" : response;

        return Arrays.stream(resp.split("\n")).map(String::trim).toList();
    }

    private String createPrompt(String text) {
        var promptTemplate = new PromptTemplate(PROMPT_TEMPLATE);
        promptTemplate.add("text", text);
        return promptTemplate.render();
    }
}
