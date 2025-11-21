package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.ApplicationStatusHistory;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaApplicationStatusHistoryRepository extends JpaRepository<ApplicationStatusHistory, Long> {
    
    List<ApplicationStatusHistory> findByApplicationId(Long applicationId);
    
    @Query("SELECT ash FROM ApplicationStatusHistory ash " +
            "WHERE ash.application.id = :applicationId " +
            "ORDER BY ash.changedAt DESC")
    List<ApplicationStatusHistory> findByApplicationIdOrderByChangedAtDesc(@Param("applicationId") Long applicationId);
    
    List<ApplicationStatusHistory> findByToStatus(ApplicationStatus status);
    
    @Query("SELECT DISTINCT ash FROM ApplicationStatusHistory ash " +
            "LEFT JOIN FETCH ash.application " +
            "LEFT JOIN FETCH ash.changedBy " +
            "WHERE ash.application.id = :applicationId " +
            "ORDER BY ash.changedAt DESC")
    List<ApplicationStatusHistory> findByApplicationIdWithRelations(@Param("applicationId") Long applicationId);
}
