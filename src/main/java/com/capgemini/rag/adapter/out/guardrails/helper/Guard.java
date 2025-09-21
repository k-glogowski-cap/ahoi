package com.capgemini.rag.adapter.out.guardrails.helper;

public interface Guard {

    boolean validate(String message);
}
