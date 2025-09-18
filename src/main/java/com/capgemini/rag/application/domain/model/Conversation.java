package com.capgemini.rag.application.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@EntityListeners(AuditingEntityListener.class)
public class Conversation {
    @Id
    @GeneratedValue(generator = "hibernate_sequence")
    @SequenceGenerator(name = "hibernate_sequence", sequenceName = "HIBERNATE_SEQUENCE", allocationSize = 100)
    private Long id;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @Version
    private Long version;
    private String title;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "conversation_id")
    @OrderBy("createdAt ASC")
    private List<ChatMessage> messages;
}
