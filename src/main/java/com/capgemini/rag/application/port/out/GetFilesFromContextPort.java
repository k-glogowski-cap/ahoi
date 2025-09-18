package com.capgemini.rag.application.port.out;

import com.capgemini.rag.application.domain.model.FileInfo;

import java.util.List;

public interface GetFilesFromContextPort {
    List<FileInfo> getFilesFromContext();
}
