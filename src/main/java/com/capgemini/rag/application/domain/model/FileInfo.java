package com.capgemini.rag.application.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
public class FileInfo {
    @Id
    @GeneratedValue(generator = "hibernate_sequence")
    @SequenceGenerator(name = "hibernate_sequence", sequenceName = "HIBERNATE_SEQUENCE", allocationSize = 100)
    private Long id;
    @Version
    private Long version;
    private LocalDateTime createdAt;

    String filename;
    long size;
    @Lob
    String chunkIds;

    public List<String> getChunkIds() {
        return Arrays.stream(chunkIds.split(",")).toList();
    }

    public void setChunkIds(List<String> chunkIds) {
        this.chunkIds = chunkIds.stream().reduce("", (a, b) -> a + "," + b);
    }
}
