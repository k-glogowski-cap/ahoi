package com.capgemini.rag.application.port.in;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UploadFilesUc {
    void upload(List<MultipartFile> files);
}
