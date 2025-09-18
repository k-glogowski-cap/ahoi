package com.capgemini.rag.application.port.out;

import org.springframework.ai.document.Document;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ReadDocumentContentPort {
    List<Document> readDocumentContent(MultipartFile file);
}
