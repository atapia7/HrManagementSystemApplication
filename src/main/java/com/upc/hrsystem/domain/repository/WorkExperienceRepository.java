package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.WorkExperience;

import java.util.List;
import java.util.Optional;

public interface WorkExperienceRepository {
    WorkExperience save(WorkExperience workExperience);
    Optional<WorkExperience> findById(Long id);
    List<WorkExperience> findAll();
    void deleteById(Long id);
    List<WorkExperience> findByAppUserId(Long appUserId);
    List<WorkExperience> findByIsCurrentJob(Boolean isCurrentJob);
    List<WorkExperience> findByCompanyName(String companyName);
}

