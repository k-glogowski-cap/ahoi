package com.capgemini.rag.application.port.out;


import com.capgemini.rag.application.domain.model.FileInfo;

public interface DeleteFileInfoPort {
    void deleteFileInfo(FileInfo fileInfo);
}
