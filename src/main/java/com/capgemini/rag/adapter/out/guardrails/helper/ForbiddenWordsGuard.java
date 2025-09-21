package com.capgemini.rag.adapter.out.guardrails.helper;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class ForbiddenWordsGuard implements Guard {

    private final static List<String> FORBIDDEN_WORDS = Arrays.asList(
            "apple", "banana"
    );

    @Override
    public boolean validate(String message) {
        var lowerCaseMessage = message.toLowerCase();
        var valid = FORBIDDEN_WORDS.stream().noneMatch(lowerCaseMessage::contains);
        return valid;
    }
}
