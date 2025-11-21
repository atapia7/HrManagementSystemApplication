package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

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
}
