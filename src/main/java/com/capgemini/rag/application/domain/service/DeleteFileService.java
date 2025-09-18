package com.capgemini.rag.application.domain.service;

import com.capgemini.rag.application.port.in.DeleteFileUc;
import com.capgemini.rag.application.port.out.DeleteFileChunksPort;
import com.capgemini.rag.application.port.out.DeleteFileInfoPort;
import com.capgemini.rag.application.port.out.DeleteFilePort;
import com.capgemini.rag.application.port.out.GetFileInfoPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteFileService implements DeleteFileUc {

    private final GetFileInfoPort getFileInfoPort;
    private final DeleteFileInfoPort deleteFileInfoPort;
    private final DeleteFileChunksPort deleteFileChunksPort;
    private final DeleteFilePort deleteFilePort;

    @Override
    public void delete(Long id) {
        var fileInfo = getFileInfoPort.getFileInfo(id);
        deleteFileChunksPort.deleteFileChunks(fileInfo.getFilename());
        deleteFilePort.delete(fileInfo.getFilename());
        deleteFileInfoPort.deleteFileInfo(fileInfo);
    }
}
