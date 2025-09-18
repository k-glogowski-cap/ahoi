package com.capgemini.rag.application.port.out;

import com.capgemini.rag.application.domain.model.FileInfo;

public interface SaveFileInfoPort {
    FileInfo saveFileInfo(FileInfo fileInfo);
}
