package com.capgemini.rag.application.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@EntityListeners(AuditingEntityListener.class)
public class ChatMessage {

    @Id
    @GeneratedValue(generator = "hibernate_sequence")
    @SequenceGenerator(name = "hibernate_sequence", sequenceName = "HIBERNATE_SEQUENCE", allocationSize = 100)
    private Long id;
    @Version
    private Long version;
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Lob
    String content;
    @Enumerated(EnumType.STRING)
    Role role;
}
