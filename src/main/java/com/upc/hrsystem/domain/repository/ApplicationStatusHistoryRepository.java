package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.ApplicationStatusHistory;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationStatusHistory.ApplicationStatusHistoryFilter;

import java.util.List;
import java.util.Optional;

public interface ApplicationStatusHistoryRepository {
    ApplicationStatusHistory save(ApplicationStatusHistory history);
    Optional<ApplicationStatusHistory> findById(Long id);
    List<ApplicationStatusHistory> findAll(ApplicationStatusHistoryFilter filter);
    List<ApplicationStatusHistory> findByApplicationId(Long applicationId);
    List<ApplicationStatusHistory> findByToStatus(ApplicationStatus status);
    List<ApplicationStatusHistory> findByChangedByUserId(Long userId);
    List<ApplicationStatusHistory> findByIsAutomated(Boolean isAutomated);
    void deleteById(Long id);
    boolean existsById(Long id);
}
