package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.JobPosting;
import com.upc.hrsystem.domain.enums.JobPostingStatus;
import com.upc.hrsystem.domain.enums.JobType;
import com.upc.hrsystem.infrastructure.DTOs.JobPosting.JobPostingFilter;

import java.util.List;
import java.util.Optional;

public interface JobPostingRepository {
    JobPosting save(JobPosting jobPosting);
    Optional<JobPosting> findById(Long id);
    List<JobPosting> findAll(JobPostingFilter filter);
    void deleteById(Long id);
    List<JobPosting> findByStatus(JobPostingStatus status);
    List<JobPosting> findByRecruiterId(Long recruiterId);
    List<JobPosting> findByCategoryId(Long categoryId);
    List<JobPosting> findByLocationId(Long locationId);
    List<JobPosting> findByJobType(JobType jobType);
}
