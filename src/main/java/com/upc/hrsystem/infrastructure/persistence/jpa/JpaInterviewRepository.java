package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Interview;
import com.upc.hrsystem.domain.enums.InterviewStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaInterviewRepository extends JpaRepository<Interview, Long> {

    @Query("SELECT DISTINCT i FROM Interview i " +
            "LEFT JOIN FETCH i.application " +
            "LEFT JOIN FETCH i.interviewer " +
            "WHERE i.application.id = :applicationId")
    List<Interview> findByApplicationIdWithRelations(@Param("applicationId") Long applicationId);

    @Query("SELECT i FROM Interview i WHERE i.application.id = :applicationId")
    List<Interview> findByApplicationId(@Param("applicationId") Long applicationId);

    @Query("SELECT i FROM Interview i WHERE i.interviewer.id = :interviewerId")
    List<Interview> findByInterviewerId(@Param("interviewerId") Long interviewerId);

    List<Interview> findByStatus(InterviewStatus status);
    
    @Query("SELECT i FROM Interview i WHERE i.status = :status ORDER BY i.scheduledDate ASC")
    List<Interview> findByStatusOrderByScheduledDate(@Param("status") InterviewStatus status);
}
