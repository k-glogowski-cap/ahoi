package com.capgemini.rag.adapter.out.splitter;

import com.capgemini.rag.adapter.out.splitter.config.TextReaderProperties;
import com.capgemini.rag.adapter.out.splitter.helper.FixedLengthTextSplitter;
import com.capgemini.rag.adapter.out.splitter.helper.ParagraphTextSplitter;
import com.capgemini.rag.adapter.out.splitter.helper.SentenceTextSplitter;
import com.capgemini.rag.adapter.out.splitter.helper.SlidingWindowTextSplitter;
import com.capgemini.rag.application.port.out.SplitFilePort;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SplitterAdapter implements SplitFilePort {

    private final TextReaderProperties textReaderProperties;
    private final FixedLengthTextSplitter fixedLengthTextSplitter;
    private final ParagraphTextSplitter paragraphTextSplitter;
    private final SentenceTextSplitter sentenceTextSplitter;
    private final SlidingWindowTextSplitter slidingWindowTextSplitter;

    @Override
    public List<Document> split(MultipartFile file) {
        var pdfReader = new PagePdfDocumentReader(file.getResource(),
                PdfDocumentReaderConfig.builder()
                        .withPagesPerDocument(textReaderProperties.pagesPerChunk())
                        .build());
        var chunks = fixedLengthTextSplitter.apply(pdfReader.get());
//        var chunks = paragraphTextSplitter.apply(pdfReader.get());
//        var chunks = sentenceTextSplitter.apply(pdfReader.get());
//        var chunks = slidingWindowTextSplitter.apply(pdfReader.get());

        return chunks;
    }
}
