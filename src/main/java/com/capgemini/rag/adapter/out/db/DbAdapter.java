package com.capgemini.rag.adapter.out.db;

import com.capgemini.rag.adapter.out.db.repo.ConversationRepo;
import com.capgemini.rag.adapter.out.db.repo.FileRepo;
import com.capgemini.rag.application.domain.model.Conversation;
import com.capgemini.rag.application.domain.model.FileInfo;
import com.capgemini.rag.application.port.out.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DbAdapter implements SaveConversationPort, GetConversationPort, GetConversationsPort, DeleteConversationPort, GetFilesFromContextPort, SaveFileInfoPort, DeleteFileInfoPort, GetFileInfoPort {

    private final ConversationRepo conversationRepo;
    private final FileRepo fileRepo;

    @Override
    public Conversation saveConversation(Conversation conversation) {
        return conversationRepo.saveAndFlush(conversation);
    }

    @Override
    public Conversation getConversation(Long id) {
        return conversationRepo.findById(id).get();
    }

    @Override
    public List<Conversation> getConversations() {
        return conversationRepo.findAll();
    }

    @Override
    public void deleteConversation(Long id) {
        conversationRepo.deleteById(id);
    }

    @Override
    public List<FileInfo> getFilesFromContext() {
        return fileRepo.findAll();
    }

    @Override
    public void deleteFileInfo(FileInfo fileInfo) {
        fileRepo.delete(fileInfo);
    }

    @Override
    public FileInfo getFileInfo(Long id) {
        return fileRepo.findById(id).get();
    }

    @Override
    public FileInfo saveFileInfo(FileInfo fileInfo) {
        return fileRepo.saveAndFlush(fileInfo);
    }
}
