package com.upc.hrsystem.application.application.document;

import com.upc.hrsystem.application.application.document.Command.DeleteApplicationDocumentCommand;
import com.upc.hrsystem.domain.repository.ApplicationDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteApplicationDocumentCommandHandler {
    private final ApplicationDocumentRepository repository;

    public void handle(DeleteApplicationDocumentCommand cmd) {
        if (!repository.findById(cmd.getDocumentId()).isPresent()) {
            throw new IllegalArgumentException("Document not found with id: " + cmd.getDocumentId());
        }

        repository.deleteById(cmd.getDocumentId());
    }
}
