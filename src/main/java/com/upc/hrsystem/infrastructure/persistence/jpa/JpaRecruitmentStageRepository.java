package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.RecruitmentStage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaRecruitmentStageRepository extends JpaRepository<RecruitmentStage, Long> {
    
    List<RecruitmentStage> findByJobPostingId(Long jobPostingId);
    
    @Query("SELECT rs FROM RecruitmentStage rs " +
            "WHERE rs.jobPosting.id = :jobPostingId " +
            "ORDER BY rs.orderIndex ASC")
    List<RecruitmentStage> findByJobPostingIdOrderByOrderIndexAsc(@Param("jobPostingId") Long jobPostingId);
    
    List<RecruitmentStage> findByIsRequired(boolean isRequired);
    
    @Query("SELECT DISTINCT rs FROM RecruitmentStage rs " +
            "LEFT JOIN FETCH rs.jobPosting " +
            "LEFT JOIN FETCH rs.createdBy " +
            "WHERE rs.jobPosting.id = :jobPostingId " +
            "ORDER BY rs.orderIndex ASC")
    List<RecruitmentStage> findByJobPostingIdWithRelations(@Param("jobPostingId") Long jobPostingId);
}
