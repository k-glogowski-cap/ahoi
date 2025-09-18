package com.capgemini.rag.adapter.out.reader.helper.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.pdfbox.rendering.PDFRenderer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ImageUtils {

    public static String convertPdfPageToImageUrl(PDFRenderer pdfRenderer, int i) throws IOException {
        var bufferedImage = pdfRenderer.renderImageWithDPI(i, 300);
        var imageAsBase64 = toBase64(bufferedImage, "jpeg");
        var dataUrl = "data:image/jpeg;base64," + imageAsBase64;
        return dataUrl;
    }


    private static String toBase64(BufferedImage image, String formatName) throws IOException {
        try (var outputStream = new ByteArrayOutputStream()) {
            ImageIO.write(image, formatName, outputStream);
            byte[] imageBytes = outputStream.toByteArray();
            return Base64.getEncoder().encodeToString(imageBytes);
        }
    }

}
