package com.capgemini.rag.application.port.in;

import com.capgemini.rag.application.domain.model.FileInfo;

import java.util.List;

public interface GetFilesFromContextUc {
    List<FileInfo> get();
}
