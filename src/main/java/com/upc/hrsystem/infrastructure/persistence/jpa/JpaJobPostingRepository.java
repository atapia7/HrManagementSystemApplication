package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.JobPosting;
import com.upc.hrsystem.domain.enums.JobPostingStatus;
import com.upc.hrsystem.domain.enums.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaJobPostingRepository extends JpaRepository<JobPosting, Long> {

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company")
    List<JobPosting> findAllWithRelations();

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "WHERE jp.id = :id")
    Optional<JobPosting> findByIdWithRelations(@Param("id") Long id);

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "WHERE jp.status = :status")
    List<JobPosting> findByStatusWithRelations(@Param("status") JobPostingStatus status);

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "WHERE jp.recruiter.id = :recruiterId")
    List<JobPosting> findByRecruiterIdWithRelations(@Param("recruiterId") Long recruiterId);

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "WHERE jp.category.id = :categoryId")
    List<JobPosting> findByCategoryIdWithRelations(@Param("categoryId") Long categoryId);

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "WHERE jp.location.id = :locationId")
    List<JobPosting> findByLocationIdWithRelations(@Param("locationId") Long locationId);

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "WHERE jp.employmentType = :employmentType")
    List<JobPosting> findByJobTypeWithRelations(@Param("employmentType") JobType jobType);
}
