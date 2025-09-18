package com.capgemini.rag.application.port.out;

import org.springframework.ai.document.Document;

import java.util.List;

public interface VectorizeFilePort {
    List<String> vectorize(List<Document> documents);
}
