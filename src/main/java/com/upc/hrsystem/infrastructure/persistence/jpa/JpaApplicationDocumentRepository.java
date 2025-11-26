package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.ApplicationDocument;
import com.upc.hrsystem.domain.enums.DocumentType;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationDocument.ApplicationDocumentFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaApplicationDocumentRepository extends JpaRepository<ApplicationDocument, Long> {
    
    @Query("SELECT DISTINCT ad FROM ApplicationDocument ad " +
            "LEFT JOIN FETCH ad.application " +
            "LEFT JOIN FETCH ad.uploadedBy " +
            "WHERE ad.application.id = :applicationId")
    List<ApplicationDocument> findByApplicationIdWithRelations(@Param("applicationId") Long applicationId);
    
    List<ApplicationDocument> findByApplicationId(Long applicationId);
    
    @Query("SELECT DISTINCT ad FROM ApplicationDocument ad " +
            "LEFT JOIN FETCH ad.application " +
            "LEFT JOIN FETCH ad.uploadedBy " +
            "WHERE ad.application.id = :applicationId AND ad.documentType = :documentType")
    List<ApplicationDocument> findByApplicationIdAndDocumentType(
            @Param("applicationId") Long applicationId,
            @Param("documentType") DocumentType documentType);

    @Query("SELECT DISTINCT ad FROM ApplicationDocument ad " +
            "LEFT JOIN FETCH ad.application " +
            "LEFT JOIN FETCH ad.uploadedBy " +
            "WHERE (:#{#filter.applicationId} IS NULL OR ad.application.id = :#{#filter.applicationId}) AND " +
            "(:#{#filter.documentType} IS NULL OR ad.documentType = :#{#filter.documentType}) AND " +
            "(:#{#filter.isMainCV} IS NULL OR ad.isMainCV = :#{#filter.isMainCV}) AND " +
            "(:#{#filter.isReviewed} IS NULL OR ad.isReviewed = :#{#filter.isReviewed}) AND " +
            "(:#{#filter.uploadedById} IS NULL OR ad.uploadedBy.id = :#{#filter.uploadedById})")
    List<ApplicationDocument> findAll(@Param("filter") ApplicationDocumentFilter filter);
}
