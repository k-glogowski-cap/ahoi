package com.capgemini.rag.adapter.out.reader.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ReaderConfiguration {

    @Bean(name = "ReaderChatClient")
    public ChatClient chatClient(ChatModel chatModel) {
        var chatClient = ChatClient.builder(chatModel)
                .defaultSystem("""
                        Extract all text from the provided file in reading order.
                        Return:
                        A clean Markdown rendering preserving headings, paragraphs, lists, and tables (use Markdown tables).
                        
                        Rules:
                        - No hallucinations. If something is unreadable, note it in warnings.
                        - Normalize whitespace; keep bullets/numbers as-is; de-hyphenate line breaks when obvious.
                        - Remove repeating headers/footers.
                        """)
                .build();

        return chatClient;
    }
}
