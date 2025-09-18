package com.capgemini.rag.application.port.out;

import com.capgemini.rag.application.domain.model.FileInfo;
import org.springframework.web.multipart.MultipartFile;

public interface SaveFilePort {
    FileInfo save(MultipartFile file);
}
