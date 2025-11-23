package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.ApplicationStatusHistory;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.domain.repository.ApplicationStatusHistoryRepository;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationStatusHistory.ApplicationStatusHistoryFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaApplicationStatusHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ApplicationStatusHistoryRepositoryImpl implements ApplicationStatusHistoryRepository {

    private final JpaApplicationStatusHistoryRepository jpaRepository;

    @Override
    public ApplicationStatusHistory save(ApplicationStatusHistory statusHistory) {
        return jpaRepository.save(statusHistory);
    }

    @Override
    public Optional<ApplicationStatusHistory> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<ApplicationStatusHistory> findAll(ApplicationStatusHistoryFilter filter) {
        return jpaRepository.findAllFiltered(filter);
    }

    @Override
    public List<ApplicationStatusHistory> findByApplicationId(Long applicationId) {
        return jpaRepository.findByApplicationId(applicationId);
    }

    @Override
    public List<ApplicationStatusHistory> findByToStatus(ApplicationStatus toStatus) {
        return jpaRepository.findByToStatus(toStatus);
    }

    @Override
    public List<ApplicationStatusHistory> findByChangedByUserId(Long userId) {
        return jpaRepository.findByChangedByUserId(userId);
    }

    @Override
    public List<ApplicationStatusHistory> findByIsAutomated(Boolean isAutomated) {
        return jpaRepository.findByIsAutomated(isAutomated);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }
}
