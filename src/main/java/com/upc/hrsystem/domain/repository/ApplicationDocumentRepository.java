package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.ApplicationDocument;
import com.upc.hrsystem.domain.enums.DocumentType;
import com.upc.hrsystem.web.dto.application.document.ApplicationDocumentFilter;

import java.util.List;
import java.util.Optional;

public interface ApplicationDocumentRepository {
    ApplicationDocument save(ApplicationDocument document);
    Optional<ApplicationDocument> findById(Long id);
    List<ApplicationDocument> findAll(ApplicationDocumentFilter filter);
    List<ApplicationDocument> findByApplicationId(Long applicationId);
    List<ApplicationDocument> findByApplicationIdAndDocumentType(Long applicationId, DocumentType documentType);
    void deleteById(Long id);
}
