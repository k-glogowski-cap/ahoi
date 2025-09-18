package com.capgemini.rag.application.domain.service;

import com.capgemini.rag.application.port.in.UploadFilesUc;
import com.capgemini.rag.application.port.out.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Log4j2
@Service
@Transactional
@RequiredArgsConstructor
public class UploadFilesService implements UploadFilesUc {

    private final SaveFilePort saveFilePort;
    private final SaveFileInfoPort saveFileInfoPort;
    private final VectorizeFilePort vectorizeFilePort;
    private final SplitFilePort splitFilePort;
    private final ReadDocumentContentPort readDocumentContentPort;

    @Override
    public void upload(List<MultipartFile> files) {
        log.info("Uploading files...");

        files.forEach(file -> {
            var fileInfo = saveFilePort.save(file);
            var documentContent = readDocumentContentPort.readDocumentContent(file);
            var chunks = splitFilePort.split(documentContent);
            vectorizeFilePort.vectorize(chunks);
            saveFileInfoPort.saveFileInfo(fileInfo);
        });

        log.info("Files uploaded successfully!");
    }
}
