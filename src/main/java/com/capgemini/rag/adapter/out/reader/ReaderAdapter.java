package com.capgemini.rag.adapter.out.reader;

import com.capgemini.rag.adapter.out.reader.helper.AiDocumentReader;
import com.capgemini.rag.adapter.out.reader.helper.SimpleDocumentReader;
import com.capgemini.rag.application.port.out.ReadDocumentContentPort;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ReaderAdapter implements ReadDocumentContentPort {

    private final SimpleDocumentReader simpleDocumentReader;
    private final AiDocumentReader aiDocumentReader;

    @Override
    public List<Document> readDocumentContent(MultipartFile file) {
        var documentContent = simpleDocumentReader.read(file);
//        var documentContent = aiDocumentReader.read(file);
        return documentContent;
    }
}
