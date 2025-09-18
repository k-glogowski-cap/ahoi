package com.capgemini.rag.adapter.out.reader.helper;

import com.capgemini.rag.adapter.out.reader.helper.utils.ImageUtils;
import lombok.SneakyThrows;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.content.Media;
import org.springframework.ai.document.Document;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class AiDocumentReader {

    private final ChatClient chatClient;

    public AiDocumentReader(@Qualifier("ReaderChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @SneakyThrows
    public List<Document> read(MultipartFile file) {
        var documentContent = new ArrayList<Document>();
        try (
                var readBuffer = new RandomAccessReadBuffer(file.getResource().getInputStream());
                var document = Loader.loadPDF(readBuffer)
        ) {
            var pdfRenderer = new PDFRenderer(document);

            for (var i = 0; i < document.getNumberOfPages(); i++) {
                var dataUrl = ImageUtils.convertPdfPageToImageUrl(pdfRenderer, i);
                var message = buildUserMessage(dataUrl);
                var pageText = chatClient.prompt().messages(message).call().content();
                var pageContent = pageTextToDocument(file, pageText, i + 1);
                documentContent.add(pageContent);
            }
        }

        return documentContent;
    }

    private static Document pageTextToDocument(MultipartFile file, String pageText, int pageNumber) {
        var pageContent = Document.builder()
                .id(UUID.randomUUID().toString())
                .text(pageText)
                .metadata(Map.of(
                        "file_name", file.getOriginalFilename(),
                        "page_number", pageNumber
                ))
                .build();
        return pageContent;
    }

    private UserMessage buildUserMessage(String dataUrl) {
        var message = UserMessage.builder()
                .text("")
                .media(
                        Media.builder()
                                .mimeType(MimeTypeUtils.IMAGE_JPEG)
                                .data(dataUrl)
                                .build()
                )
                .build();
        return message;
    }
}
