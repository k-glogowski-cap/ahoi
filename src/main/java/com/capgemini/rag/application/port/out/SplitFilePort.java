package com.capgemini.rag.application.port.out;

import org.springframework.ai.document.Document;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface SplitFilePort {
    List<Document> split(MultipartFile file);
}
