package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.JobPosting;
import com.upc.hrsystem.domain.enums.JobPostingStatus;
import com.upc.hrsystem.domain.enums.JobType;
import com.upc.hrsystem.domain.repository.JobPostingRepository;
import com.upc.hrsystem.infrastructure.DTOs.JobPosting.JobPostingFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaJobPostingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
    public class JobPostingRepositoryImpl implements JobPostingRepository {

    private final JpaJobPostingRepository jpaRepository;

    @Override
    public JobPosting save(JobPosting jobPosting) {
        return jpaRepository.save(jobPosting);
    }

    @Override
    public Optional<JobPosting> findById(Long id) {
        return jpaRepository.findByIdWithRelations(id);
    }

    @Override
    public List<JobPosting> findAll(JobPostingFilter filter) {
        return jpaRepository.findAllFiltered(filter);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<JobPosting> findByStatus(JobPostingStatus status) {
        return jpaRepository.findByStatusWithRelations(status);
    }

    @Override
    public List<JobPosting> findByRecruiterId(Long recruiterId) {
        return jpaRepository.findByRecruiterIdWithRelations(recruiterId);
    }

    @Override
    public List<JobPosting> findByCategoryId(Long categoryId) {
        return jpaRepository.findByCategoryIdWithRelations(categoryId);
    }

    @Override
    public List<JobPosting> findByLocationId(Long locationId) {
        return jpaRepository.findByLocationIdWithRelations(locationId);
    }

    @Override
    public List<JobPosting> findByJobType(JobType jobType) {
        return jpaRepository.findByJobTypeWithRelations(jobType);
    }
}
