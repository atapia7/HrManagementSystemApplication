package com.upc.hrsystem.application.WorkExperience.Query;

import com.upc.hrsystem.domain.entity.WorkExperience;
import com.upc.hrsystem.domain.repository.WorkExperienceRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class GetWorkExperienceQueryHandler {
    private final WorkExperienceRepository repository;

    public Optional<WorkExperience> findById(Long id) {
        return repository.findById(id);
    }

    public List<WorkExperience> findAll() {
        return repository.findAll();
    }

    public List<WorkExperience> findByAppUserId(Long appUserId) {
        return repository.findByAppUserId(appUserId);
    }

    public List<WorkExperience> findByIsCurrentJob(Boolean isCurrentJob) {
        return repository.findByIsCurrentJob(isCurrentJob);
    }

    public List<WorkExperience> findByCompanyName(String companyName) {
        return repository.findByCompanyName(companyName);
    }
}

