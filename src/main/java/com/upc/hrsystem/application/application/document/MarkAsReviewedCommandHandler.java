package com.upc.hrsystem.application.application.document;

import com.upc.hrsystem.application.application.document.Command.MarkAsReviewedCommand;
import com.upc.hrsystem.domain.entity.ApplicationDocument;
import com.upc.hrsystem.domain.repository.ApplicationDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class MarkAsReviewedCommandHandler {
    private final ApplicationDocumentRepository repository;

    public void handle(MarkAsReviewedCommand cmd) {
        ApplicationDocument document = repository.findById(cmd.getDocumentId())
                .orElseThrow(() -> new IllegalArgumentException("Document not found with id: " + cmd.getDocumentId()));

        document.markAsReviewed();

        repository.save(document);
    }
}
