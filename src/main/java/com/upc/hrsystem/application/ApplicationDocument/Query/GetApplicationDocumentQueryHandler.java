package com.upc.hrsystem.application.ApplicationDocument.Query;

import com.upc.hrsystem.domain.entity.ApplicationDocument;
import com.upc.hrsystem.domain.enums.DocumentType;
import com.upc.hrsystem.domain.repository.ApplicationDocumentRepository;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationDocument.ApplicationDocumentFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetApplicationDocumentQueryHandler {
    private final ApplicationDocumentRepository repository;

    @Transactional(readOnly = true)
    public Optional<ApplicationDocument> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<ApplicationDocument> findByApplicationId(Long applicationId) {
        return repository.findByApplicationId(applicationId);
    }

    @Transactional(readOnly = true)
    public List<ApplicationDocument> findByApplicationIdAndDocumentType(Long applicationId, DocumentType documentType) {
        return repository.findByApplicationIdAndDocumentType(applicationId, documentType);
    }

    @Transactional(readOnly = true)
    public List<ApplicationDocument> findAll(ApplicationDocumentFilter filter) {
        return repository.findAll(filter);
    }
}
