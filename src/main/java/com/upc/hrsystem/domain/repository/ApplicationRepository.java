package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.infrastructure.DTOs.Application.ApplicationFilter;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository {
    Application save(Application application);
    Optional<Application> findById(Long id);
    List<Application> findAll(ApplicationFilter filter);
    void deleteById(Long id);
    List<Application> findByJobPostingId(Long jobPostingId);
    List<Application> findByAppUserId(Long appUserId);
    List<Application> findByStatus(ApplicationStatus status);
}
