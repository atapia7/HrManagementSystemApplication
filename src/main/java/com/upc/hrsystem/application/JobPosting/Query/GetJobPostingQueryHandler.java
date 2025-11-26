package com.upc.hrsystem.application.JobPosting.Query;

import com.upc.hrsystem.domain.entity.JobPosting;
import com.upc.hrsystem.domain.enums.JobPostingStatus;
import com.upc.hrsystem.domain.repository.JobPostingRepository;
import com.upc.hrsystem.infrastructure.DTOs.JobPosting.JobPostingFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetJobPostingQueryHandler {
    private final JobPostingRepository repository;

    @Transactional(readOnly = true)
    public Optional<JobPosting> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<JobPosting> findByStatus(JobPostingStatus status) {
        return repository.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<JobPosting> findByRecruiterId(Long recruiterId) {
        return repository.findByRecruiterId(recruiterId);
    }

    @Transactional(readOnly = true)
    public List<JobPosting> findByCategoryId(Long categoryId) {
        return repository.findByCategoryId(categoryId);
    }

    @Transactional(readOnly = true)
    public List<JobPosting> findByLocationId(Long locationId) {
        return repository.findByLocationId(locationId);
    }

    @Transactional(readOnly = true)
    public List<JobPosting> findAll(JobPostingFilter filter) {
        return repository.findAll(filter);
    }
}
