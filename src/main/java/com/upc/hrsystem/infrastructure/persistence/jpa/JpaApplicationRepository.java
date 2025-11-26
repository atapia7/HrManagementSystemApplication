package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.infrastructure.DTOs.Application.ApplicationFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaApplicationRepository extends JpaRepository<Application, Long> {
    
    @Query("SELECT DISTINCT app FROM Application app " +
            "LEFT JOIN FETCH app.jobPosting " +
            "LEFT JOIN FETCH app.appUser " +
            "WHERE app.jobPosting.id = :jobPostingId")
    List<Application> findByJobPostingIdWithRelations(@Param("jobPostingId") Long jobPostingId);
    
    @Query("SELECT DISTINCT app FROM Application app " +
            "LEFT JOIN FETCH app.jobPosting " +
            "LEFT JOIN FETCH app.appUser " +
            "WHERE app.appUser.id = :appUserId")
    List<Application> findByAppUserIdWithRelations(@Param("appUserId") Long appUserId);
    
    @Query("SELECT DISTINCT app FROM Application app " +
            "LEFT JOIN FETCH app.jobPosting " +
            "LEFT JOIN FETCH app.appUser " +
            "WHERE app.status = :status")
    List<Application> findByStatusWithRelations(@Param("status") ApplicationStatus status);
    
    List<Application> findByJobPostingId(Long jobPostingId);
    List<Application> findByAppUserId(Long appUserId);
    List<Application> findByStatus(ApplicationStatus status);

    @Query("SELECT DISTINCT app FROM Application app " +
            "LEFT JOIN FETCH app.jobPosting " +
            "LEFT JOIN FETCH app.appUser " +
            "LEFT JOIN FETCH app.reviewedBy " +
            "LEFT JOIN FETCH app.currentStage " +
            "WHERE (:#{#filter.jobPostingId} IS NULL OR app.jobPosting.id = :#{#filter.jobPostingId}) AND " +
            "(:#{#filter.appUserId} IS NULL OR app.appUser.id = :#{#filter.appUserId}) AND " +
            "(:#{#filter.status} IS NULL OR app.status = :#{#filter.status}) AND " +
            "(:#{#filter.source} IS NULL OR app.source = :#{#filter.source}) AND " +
            "(:#{#filter.reviewedById} IS NULL OR app.reviewedBy.id = :#{#filter.reviewedById}) AND " +
            "(:#{#filter.currentStageId} IS NULL OR app.currentStage.id = :#{#filter.currentStageId})")
    List<Application> findAll(@Param("filter") ApplicationFilter filter);
}
