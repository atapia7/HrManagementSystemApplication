package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.ApplicationStatusHistory;
import com.upc.hrsystem.domain.enums.ApplicationStatus;

import java.util.List;
import java.util.Optional;

public interface ApplicationStatusHistoryRepository {
    ApplicationStatusHistory save(ApplicationStatusHistory history);
    Optional<ApplicationStatusHistory> findById(Long id);
    List<ApplicationStatusHistory> findAll();
    List<ApplicationStatusHistory> findByApplicationId(Long applicationId);
    List<ApplicationStatusHistory> findByApplicationIdOrderByChangedAtDesc(Long applicationId);
    List<ApplicationStatusHistory> findByToStatus(ApplicationStatus status);
    void deleteById(Long id);
}
