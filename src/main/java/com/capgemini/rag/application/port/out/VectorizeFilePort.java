package com.capgemini.rag.application.port.out;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface VectorizeFilePort {
    List<String> vectorize(MultipartFile file);
}
