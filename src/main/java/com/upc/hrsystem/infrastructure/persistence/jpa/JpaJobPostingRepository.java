package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.JobPosting;
import com.upc.hrsystem.domain.enums.JobPostingStatus;
import com.upc.hrsystem.domain.enums.JobType;
import com.upc.hrsystem.infrastructure.DTOs.JobPosting.JobPostingFilter;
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
            "LEFT JOIN FETCH jp.company " +
            "LEFT JOIN FETCH jp.hiringTeam " +
            "LEFT JOIN FETCH jp.requiredSkills")
    List<JobPosting> findAllWithRelations();

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "LEFT JOIN FETCH jp.hiringTeam " +
            "LEFT JOIN FETCH jp.requiredSkills " +
            "WHERE jp.id = :id")
    Optional<JobPosting> findByIdWithRelations(@Param("id") Long id);

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "LEFT JOIN FETCH jp.hiringTeam " +
            "LEFT JOIN FETCH jp.requiredSkills " +
            "WHERE jp.status = :status")
    List<JobPosting> findByStatusWithRelations(@Param("status") JobPostingStatus status);

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "LEFT JOIN FETCH jp.hiringTeam " +
            "LEFT JOIN FETCH jp.requiredSkills " +
            "WHERE jp.recruiter.id = :recruiterId")
    List<JobPosting> findByRecruiterIdWithRelations(@Param("recruiterId") Long recruiterId);

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "LEFT JOIN FETCH jp.hiringTeam " +
            "LEFT JOIN FETCH jp.requiredSkills " +
            "WHERE jp.category.id = :categoryId")
    List<JobPosting> findByCategoryIdWithRelations(@Param("categoryId") Long categoryId);

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "LEFT JOIN FETCH jp.hiringTeam " +
            "LEFT JOIN FETCH jp.requiredSkills " +
            "WHERE jp.location.id = :locationId")
    List<JobPosting> findByLocationIdWithRelations(@Param("locationId") Long locationId);

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "LEFT JOIN FETCH jp.hiringTeam " +
            "LEFT JOIN FETCH jp.requiredSkills " +
            "WHERE jp.employmentType = :employmentType")
    List<JobPosting> findByJobTypeWithRelations(@Param("employmentType") JobType jobType);

    @Query("SELECT DISTINCT jp FROM JobPosting jp " +
            "LEFT JOIN FETCH jp.category " +
            "LEFT JOIN FETCH jp.location " +
            "LEFT JOIN FETCH jp.recruiter " +
            "LEFT JOIN FETCH jp.company " +
            "LEFT JOIN FETCH jp.hiringTeam " +
            "LEFT JOIN FETCH jp.requiredSkills " +
            "WHERE (:#{#filter.companyId} IS NULL OR jp.company.id = :#{#filter.companyId}) AND " +
            "(:#{#filter.categoryId} IS NULL OR jp.category.id = :#{#filter.categoryId}) AND " +
            "(:#{#filter.locationId} IS NULL OR jp.location.id = :#{#filter.locationId}) AND " +
            "(:#{#filter.status} IS NULL OR jp.status = :#{#filter.status}) AND " +
            "(:#{#filter.employmentType} IS NULL OR jp.employmentType = :#{#filter.employmentType}) AND " +
            "(:#{#filter.experienceLevel} IS NULL OR jp.experienceLevel = :#{#filter.experienceLevel}) AND " +
            "(:#{#filter.minimumEducation} IS NULL OR jp.minimumEducation = :#{#filter.minimumEducation}) AND " +
            "(:#{#filter.salaryMin} IS NULL OR jp.salaryMin >= :#{#filter.salaryMin}) AND " +
            "(:#{#filter.salaryMax} IS NULL OR jp.salaryMax <= :#{#filter.salaryMax}) AND " +
            "(:#{#filter.recruiterId} IS NULL OR jp.recruiter.id = :#{#filter.recruiterId}) AND " +
            "(:#{#filter.hiringTeamId} IS NULL OR jp.hiringTeam.id = :#{#filter.hiringTeamId})")
    List<JobPosting> findAllFiltered(@Param("filter") JobPostingFilter filter);
}
