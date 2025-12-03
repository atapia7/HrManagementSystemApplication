package com.upc.hrsystem.application.application.document;

import com.upc.hrsystem.application.application.document.Command.MarkAsMainCVCommand;
import com.upc.hrsystem.domain.entity.ApplicationDocument;
import com.upc.hrsystem.domain.repository.ApplicationDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class MarkAsMainCVCommandHandler {
    private final ApplicationDocumentRepository repository;

    public void handle(MarkAsMainCVCommand cmd) {
        ApplicationDocument document = repository.findById(cmd.getDocumentId())
                .orElseThrow(() -> new IllegalArgumentException("Document not found with id: " + cmd.getDocumentId()));

        // Desmarcar otros CVs principales de la misma aplicación
        List<ApplicationDocument> applicationDocs = repository.findByApplicationId(document.getApplication().getId());
        for (ApplicationDocument doc : applicationDocs) {
            if (doc.isMainCV() && !doc.getId().equals(document.getId())) {
                doc.unmarkAsMainCV();
                repository.save(doc);
            }
        }

        // Marcar este como principal
        document.markAsMainCV();
        repository.save(document);
    }
}
