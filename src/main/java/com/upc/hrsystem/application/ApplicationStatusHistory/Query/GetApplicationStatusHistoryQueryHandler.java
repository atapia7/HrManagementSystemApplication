package com.upc.hrsystem.application.ApplicationStatusHistory.Query;

import com.upc.hrsystem.domain.entity.ApplicationStatusHistory;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.domain.repository.ApplicationStatusHistoryRepository;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationStatusHistory.ApplicationStatusHistoryFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetApplicationStatusHistoryQueryHandler {

    private final ApplicationStatusHistoryRepository statusHistoryRepository;

    public Optional<ApplicationStatusHistory> findById(Long id) {
        return statusHistoryRepository.findById(id);
    }

    public List<ApplicationStatusHistory> findByApplicationId(Long applicationId) {
        return statusHistoryRepository.findByApplicationId(applicationId);
    }

    public List<ApplicationStatusHistory> findByToStatus(ApplicationStatus toStatus) {
        return statusHistoryRepository.findByToStatus(toStatus);
    }

    public List<ApplicationStatusHistory> findByChangedByUserId(Long userId) {
        return statusHistoryRepository.findByChangedByUserId(userId);
    }

    public List<ApplicationStatusHistory> findByIsAutomated(Boolean isAutomated) {
        return statusHistoryRepository.findByIsAutomated(isAutomated);
    }

    public List<ApplicationStatusHistory> findAll(ApplicationStatusHistoryFilter filter) {
        return statusHistoryRepository.findAll(filter);
    }
}
