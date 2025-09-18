package com.capgemini.rag.adapter.out.reader.helper;

import com.capgemini.rag.adapter.out.reader.config.TextReaderProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SimpleDocumentReader {

    private final TextReaderProperties textReaderProperties;

    public List<Document> read(MultipartFile file) {
        var pdfReader = new PagePdfDocumentReader(file.getResource(),
                PdfDocumentReaderConfig.builder()
                        .withPagesPerDocument(textReaderProperties.pagesPerChunk())
                        .build());

        return pdfReader.get();
    }
}
