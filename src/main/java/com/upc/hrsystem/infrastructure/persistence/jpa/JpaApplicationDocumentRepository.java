package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.ApplicationDocument;
import com.upc.hrsystem.domain.enums.DocumentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaApplicationDocumentRepository extends JpaRepository<ApplicationDocument, Long> {
    
    @Query("SELECT DISTINCT ad FROM ApplicationDocument ad " +
            "LEFT JOIN FETCH ad.application " +
            "WHERE ad.application.id = :applicationId")
    List<ApplicationDocument> findByApplicationIdWithRelations(@Param("applicationId") Long applicationId);
    
    List<ApplicationDocument> findByApplicationId(Long applicationId);
    
    @Query("SELECT ad FROM ApplicationDocument ad " +
            "WHERE ad.application.id = :applicationId AND ad.documentType = :documentType")
    List<ApplicationDocument> findByApplicationIdAndDocumentType(
            @Param("applicationId") Long applicationId,
            @Param("documentType") DocumentType documentType);
}
