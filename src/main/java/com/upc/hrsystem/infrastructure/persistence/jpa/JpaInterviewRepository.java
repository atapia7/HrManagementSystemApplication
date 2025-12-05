package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Interview;
import com.upc.hrsystem.domain.enums.InterviewStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaInterviewRepository extends JpaRepository<Interview, Long> {

    // ==================== Con JOIN FETCH para evitar LazyInitializationException ====================

    @Query("SELECT DISTINCT i FROM Interview i " +
            "LEFT JOIN FETCH i.application a " +
            "LEFT JOIN FETCH a.appUser " +
            "LEFT JOIN FETCH a.jobPosting " +
            "LEFT JOIN FETCH i.interviewer")
    List<Interview> findAllWithRelations();

    @Query("SELECT i FROM Interview i " +
            "LEFT JOIN FETCH i.application a " +
            "LEFT JOIN FETCH a.appUser " +
            "LEFT JOIN FETCH a.jobPosting " +
            "LEFT JOIN FETCH i.interviewer " +
            "WHERE i.id = :id")
    Optional<Interview> findByIdWithRelations(@Param("id") Long id);

    @Query("SELECT DISTINCT i FROM Interview i " +
            "LEFT JOIN FETCH i.application a " +
            "LEFT JOIN FETCH a.appUser " +
            "LEFT JOIN FETCH a.jobPosting " +
            "LEFT JOIN FETCH i.interviewer " +
            "WHERE i.application.id = :applicationId")
    List<Interview> findByApplicationIdWithRelations(@Param("applicationId") Long applicationId);

    @Query("SELECT DISTINCT i FROM Interview i " +
            "LEFT JOIN FETCH i.application a " +
            "LEFT JOIN FETCH a.appUser " +
            "LEFT JOIN FETCH a.jobPosting " +
            "LEFT JOIN FETCH i.interviewer " +
            "WHERE i.interviewer.id = :interviewerId")
    List<Interview> findByInterviewerIdWithRelations(@Param("interviewerId") Long interviewerId);

    @Query("SELECT DISTINCT i FROM Interview i " +
            "LEFT JOIN FETCH i.application a " +
            "LEFT JOIN FETCH a.appUser " +
            "LEFT JOIN FETCH a.jobPosting " +
            "LEFT JOIN FETCH i.interviewer " +
            "WHERE i.status = :status " +
            "ORDER BY i.scheduledDate ASC")
    List<Interview> findByStatusWithRelations(@Param("status") InterviewStatus status);

    // ==================== Sin JOIN FETCH (para uso interno) ====================

    @Query("SELECT i FROM Interview i WHERE i.application.id = :applicationId")
    List<Interview> findByApplicationId(@Param("applicationId") Long applicationId);

    @Query("SELECT i FROM Interview i WHERE i.interviewer.id = :interviewerId")
    List<Interview> findByInterviewerId(@Param("interviewerId") Long interviewerId);

    List<Interview> findByStatus(InterviewStatus status);
}
