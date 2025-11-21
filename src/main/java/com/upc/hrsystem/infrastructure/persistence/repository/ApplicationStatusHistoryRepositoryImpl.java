package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.ApplicationStatusHistory;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.domain.repository.ApplicationStatusHistoryRepository;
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
    public ApplicationStatusHistory save(ApplicationStatusHistory history) {
        return jpaRepository.save(history);
    }

    @Override
    public Optional<ApplicationStatusHistory> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<ApplicationStatusHistory> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public List<ApplicationStatusHistory> findByApplicationId(Long applicationId) {
        return jpaRepository.findByApplicationId(applicationId);
    }

    @Override
    public List<ApplicationStatusHistory> findByApplicationIdOrderByChangedAtDesc(Long applicationId) {
        return jpaRepository.findByApplicationIdOrderByChangedAtDesc(applicationId);
    }

    @Override
    public List<ApplicationStatusHistory> findByToStatus(ApplicationStatus status) {
        return jpaRepository.findByToStatus(status);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
