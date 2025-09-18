package com.capgemini.rag.application.domain.service;

import com.capgemini.rag.application.domain.model.FileInfo;
import com.capgemini.rag.application.port.in.GetFilesFromContextUc;
import com.capgemini.rag.application.port.out.GetFilesFromContextPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class GetFilesFromContextService implements GetFilesFromContextUc {

    private final GetFilesFromContextPort getFilesFromContextPort;

    @Override
    public List<FileInfo> get() {
        return getFilesFromContextPort.getFilesFromContext();
    }
}
