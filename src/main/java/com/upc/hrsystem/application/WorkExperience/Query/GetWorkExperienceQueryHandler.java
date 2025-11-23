package com.upc.hrsystem.application.WorkExperience.Query;

import com.upc.hrsystem.domain.entity.WorkExperience;
import com.upc.hrsystem.domain.repository.WorkExperienceRepository;
import com.upc.hrsystem.infrastructure.DTOs.WorkExperience.WorkExperienceFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetWorkExperienceQueryHandler {
    private final WorkExperienceRepository repository;

    @Transactional(readOnly = true)
    public Optional<WorkExperience> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<WorkExperience> findByAppUserId(Long userId) {
        return repository.findByAppUserId(userId);
    }

    @Transactional(readOnly = true)
    public List<WorkExperience> findByIsCurrentJob(Boolean isCurrentJob) {
        return repository.findByIsCurrentJob(isCurrentJob);
    }

    @Transactional(readOnly = true)
    public List<WorkExperience> findByCompanyName(String companyName) {
        return repository.findByCompanyName(companyName);
    }

    @Transactional(readOnly = true)
    public List<WorkExperience> findAll(WorkExperienceFilter filter) {
        return repository.findAll(filter);
    }
}
