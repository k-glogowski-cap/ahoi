package com.capgemini.rag.adapter.out.splitter.helper;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ParagraphTextSplitter extends TextSplitter {

    @Override
    protected List<String> splitIntoChunks(String text) {
        var paragraphs = new ArrayList<String>();

        if (text == null || text.isBlank()) {
            return paragraphs;
        }

        // Normalize line endings and split by double newline
        var rawParagraphs = text.replace("\r\n", "\n").split("\\n\\s*\\n");

        for (var para : rawParagraphs) {
            var trimmed = para.trim();
            if (!trimmed.isEmpty()) {
                paragraphs.add(trimmed);
            }
        }

        return paragraphs;
    }

}
