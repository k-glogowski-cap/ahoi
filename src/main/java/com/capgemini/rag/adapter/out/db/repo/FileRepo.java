package com.capgemini.rag.adapter.out.db.repo;

import com.capgemini.rag.application.domain.model.FileInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileRepo extends JpaRepository<FileInfo, Long> {
}
