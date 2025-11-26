package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.ApplicationDocument;
import com.upc.hrsystem.domain.enums.DocumentType;
import com.upc.hrsystem.domain.repository.ApplicationDocumentRepository;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationDocument.ApplicationDocumentFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaApplicationDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ApplicationDocumentRepositoryImpl implements ApplicationDocumentRepository {

    private final JpaApplicationDocumentRepository jpaRepository;

    @Override
    public ApplicationDocument save(ApplicationDocument document) {
        return jpaRepository.save(document);
    }

    @Override
    public Optional<ApplicationDocument> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<ApplicationDocument> findAll(ApplicationDocumentFilter filter) {
        return jpaRepository.findAll(filter);
    }

    @Override
    public List<ApplicationDocument> findByApplicationId(Long applicationId) {
        return jpaRepository.findByApplicationIdWithRelations(applicationId);
    }

    @Override
    public List<ApplicationDocument> findByApplicationIdAndDocumentType(Long applicationId, DocumentType documentType) {
        return jpaRepository.findByApplicationIdAndDocumentType(applicationId, documentType);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
