package com.capgemini.rag.adapter.out.db.repo;

import com.capgemini.rag.application.domain.model.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConversationRepo extends JpaRepository<Conversation, Long> {
}
