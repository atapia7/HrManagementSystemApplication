package com.upc.hrsystem.application.application.document;

import com.upc.hrsystem.application.application.document.Command.UpdateApplicationDocumentCommand;
import com.upc.hrsystem.domain.entity.ApplicationDocument;
import com.upc.hrsystem.domain.repository.ApplicationDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateApplicationDocumentCommandHandler {
    private final ApplicationDocumentRepository repository;

    public void handle(UpdateApplicationDocumentCommand cmd) {
        ApplicationDocument document = repository.findById(cmd.getDocumentId())
                .orElseThrow(() -> new IllegalArgumentException("Document not found with id: " + cmd.getDocumentId()));

        document.updateFileInfo(
                cmd.getFileName(),
                cmd.getFilePath(),
                cmd.getFileUrl(),
                cmd.getFileSizeBytes(),
                cmd.getMimeType()
        );

        repository.save(document);
    }
}
