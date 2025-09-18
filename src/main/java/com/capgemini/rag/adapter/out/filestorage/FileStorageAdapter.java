package com.capgemini.rag.adapter.out.filestorage;

import com.capgemini.rag.application.domain.model.FileInfo;
import com.capgemini.rag.application.port.out.DeleteFilePort;
import com.capgemini.rag.application.port.out.SaveFilePort;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Slf4j
@Component
public class FileStorageAdapter implements SaveFilePort, DeleteFilePort {

    private final String uploadDir;

    FileStorageAdapter(@Value("${application.filestore.upload.dir}") String uploadDir) throws IOException {
        var userDir = System.getProperty("user.dir");
        var path = Paths.get(userDir, uploadDir);
        this.uploadDir = path.toAbsolutePath().toString();
        Files.createDirectories(path);
        FileUtils.cleanDirectory(path.toFile());
    }

    @Override
    @SneakyThrows
    public FileInfo save(MultipartFile file) {
        Path path = Paths.get(uploadDir, file.getOriginalFilename());
        Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        return pathToFile(path);
    }

    @Override
    @SneakyThrows
    public void delete(String name) {
        FileUtils.delete(Path.of(uploadDir, name).toFile());
    }

    @SneakyThrows
    private FileInfo pathToFile(Path path) {
        var attributes = Files.readAttributes(path, BasicFileAttributes.class);
        return FileInfo.builder()
                .filename(path.getFileName().toString())
                .size(attributes.size())
                .createdAt(LocalDateTime.ofInstant(attributes.lastModifiedTime().toInstant(), ZoneId.systemDefault()))
                .build();
    }
}
