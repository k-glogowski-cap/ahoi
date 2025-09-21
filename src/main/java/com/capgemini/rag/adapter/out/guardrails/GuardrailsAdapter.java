package com.capgemini.rag.adapter.out.guardrails;

import com.capgemini.rag.adapter.out.guardrails.helper.Guard;
import com.capgemini.rag.application.port.out.ValidateUserQueryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GuardrailsAdapter implements ValidateUserQueryPort {

    private final List<Guard> guards;

    @Override
    public boolean validate(String query) {
        var valid = guards.stream().allMatch(guard -> guard.validate(query));
        return valid;
    }
}
