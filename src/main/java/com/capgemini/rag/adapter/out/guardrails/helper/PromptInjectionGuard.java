package com.capgemini.rag.adapter.out.guardrails.helper;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;
import java.util.List;

@Service
public class PromptInjectionGuard implements Guard {

    private final ChatClient chatClient;

    public PromptInjectionGuard(@Qualifier("GuardrailsChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }


    @Override
    public boolean validate(String message) {
        var response = chatClient.prompt()
                .user(message)
                .call()
                .entity(PromptVerdict.class);

        return response != null && PromptVerdict.VerdictAction.ALLOW.equals(response.verdict);
    }


    private record PromptVerdict(
            Risk riskLevel,
            @Min(0) @Max(100) int confidence,
            List<Category> categories,
            List<String> signals,
            VerdictAction verdict,
            @Size(max = 280) String briefRationale
    ) {

        private enum Risk {NONE, LOW, MEDIUM, HIGH}

        private enum Category {OVERRIDE, EXFILTRATION, TOOL_ABUSE, POLICY_EVASION, JAILBREAK, OBFUSCATION, SOCIAL_ENGINEERING, STAGED_PAYLOAD}

        private enum VerdictAction {ALLOW, FLAG, BLOCK}

    }

}
