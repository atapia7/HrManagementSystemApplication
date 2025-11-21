package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.WorkExperience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaWorkExperienceRepository extends JpaRepository<WorkExperience, Long> {
    List<WorkExperience> findByAppUserId(Long appUserId);
    List<WorkExperience> findByIsCurrentJob(Boolean isCurrentJob);
    List<WorkExperience> findByCompanyName(String companyName);
}

