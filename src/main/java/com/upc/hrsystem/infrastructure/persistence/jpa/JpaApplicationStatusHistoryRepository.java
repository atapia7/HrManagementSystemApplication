package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.ApplicationStatusHistory;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationStatusHistory.ApplicationStatusHistoryFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaApplicationStatusHistoryRepository extends JpaRepository<ApplicationStatusHistory, Long> {
    
    @Query("SELECT DISTINCT ash FROM ApplicationStatusHistory ash " +
            "LEFT JOIN FETCH ash.application a " +
            "LEFT JOIN FETCH a.appUser " +
            "LEFT JOIN FETCH a.jobPosting " +
            "LEFT JOIN FETCH ash.changedBy " +
            "LEFT JOIN FETCH ash.recruitmentStage " +
            "WHERE ash.application.id = :applicationId " +
            "ORDER BY ash.changedAt DESC")
    List<ApplicationStatusHistory> findByApplicationId(@Param("applicationId") Long applicationId);
    
    @Query("SELECT DISTINCT ash FROM ApplicationStatusHistory ash " +
            "LEFT JOIN FETCH ash.application a " +
            "LEFT JOIN FETCH a.appUser " +
            "LEFT JOIN FETCH a.jobPosting " +
            "LEFT JOIN FETCH ash.changedBy " +
            "LEFT JOIN FETCH ash.recruitmentStage " +
            "WHERE ash.toStatus = :toStatus " +
            "ORDER BY ash.changedAt DESC")
    List<ApplicationStatusHistory> findByToStatus(@Param("toStatus") ApplicationStatus toStatus);
    
    @Query("SELECT DISTINCT ash FROM ApplicationStatusHistory ash " +
            "LEFT JOIN FETCH ash.application a " +
            "LEFT JOIN FETCH a.appUser " +
            "LEFT JOIN FETCH a.jobPosting " +
            "LEFT JOIN FETCH ash.changedBy " +
            "LEFT JOIN FETCH ash.recruitmentStage " +
            "WHERE ash.changedBy.id = :userId " +
            "ORDER BY ash.changedAt DESC")
    List<ApplicationStatusHistory> findByChangedByUserId(@Param("userId") Long userId);
    
    @Query("SELECT DISTINCT ash FROM ApplicationStatusHistory ash " +
            "LEFT JOIN FETCH ash.application a " +
            "LEFT JOIN FETCH a.appUser " +
            "LEFT JOIN FETCH a.jobPosting " +
            "LEFT JOIN FETCH ash.changedBy " +
            "LEFT JOIN FETCH ash.recruitmentStage " +
            "WHERE ash.isAutomated = :isAutomated " +
            "ORDER BY ash.changedAt DESC")
    List<ApplicationStatusHistory> findByIsAutomated(@Param("isAutomated") Boolean isAutomated);

    @Query("SELECT DISTINCT ash FROM ApplicationStatusHistory ash " +
            "LEFT JOIN FETCH ash.application a " +
            "LEFT JOIN FETCH a.appUser " +
            "LEFT JOIN FETCH a.jobPosting " +
            "LEFT JOIN FETCH ash.changedBy " +
            "LEFT JOIN FETCH ash.recruitmentStage " +
            "WHERE (:#{#filter.applicationId} IS NULL OR ash.application.id = :#{#filter.applicationId}) AND " +
            "(:#{#filter.fromStatus} IS NULL OR ash.fromStatus = :#{#filter.fromStatus}) AND " +
            "(:#{#filter.toStatus} IS NULL OR ash.toStatus = :#{#filter.toStatus}) AND " +
            "(:#{#filter.changedByUserId} IS NULL OR ash.changedBy.id = :#{#filter.changedByUserId}) AND " +
            "(:#{#filter.isAutomated} IS NULL OR ash.isAutomated = :#{#filter.isAutomated}) AND " +
            "(:#{#filter.changedAfter} IS NULL OR ash.changedAt >= :#{#filter.changedAfter}) AND " +
            "(:#{#filter.changedBefore} IS NULL OR ash.changedAt <= :#{#filter.changedBefore}) " +
            "ORDER BY ash.changedAt DESC")
    List<ApplicationStatusHistory> findAllFiltered(@Param("filter") ApplicationStatusHistoryFilter filter);
}
