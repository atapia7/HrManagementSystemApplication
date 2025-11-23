package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.WorkExperience;
import com.upc.hrsystem.domain.repository.WorkExperienceRepository;
import com.upc.hrsystem.infrastructure.DTOs.WorkExperience.WorkExperienceFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaWorkExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class WorkExperienceRepositoryImpl implements WorkExperienceRepository {

    private final JpaWorkExperienceRepository jpaRepository;

    @Override
    public WorkExperience save(WorkExperience workExperience) {
        return jpaRepository.save(workExperience);
    }

    @Override
    public Optional<WorkExperience> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<WorkExperience> findAll(WorkExperienceFilter filter) {
        return jpaRepository.findAllFiltered(filter);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<WorkExperience> findByAppUserId(Long appUserId) {
        return jpaRepository.findByAppUserId(appUserId);
    }

    @Override
    public List<WorkExperience> findByIsCurrentJob(Boolean isCurrentJob) {
        return jpaRepository.findByIsCurrentJob(isCurrentJob);
    }

    @Override
    public List<WorkExperience> findByCompanyName(String companyName) {
        return jpaRepository.findByCompanyName(companyName);
    }
}

