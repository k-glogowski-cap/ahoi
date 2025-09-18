package com.capgemini.rag.application.port.out;

import java.util.List;

public interface DeleteFileChunksPort {
    void deleteFileChunks(List<String> ids);
}
