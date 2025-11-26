package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.domain.repository.ApplicationRepository;
import com.upc.hrsystem.infrastructure.DTOs.Application.ApplicationFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ApplicationRepositoryImpl implements ApplicationRepository {

    private final JpaApplicationRepository jpaRepository;

    @Override
    public Application save(Application application) {
        return jpaRepository.save(application);
    }

    @Override
    public Optional<Application> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Application> findAll(ApplicationFilter filter) {
        return jpaRepository.findAll(filter);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<Application> findByJobPostingId(Long jobPostingId) {
        return jpaRepository.findByJobPostingIdWithRelations(jobPostingId);
    }

    @Override
    public List<Application> findByAppUserId(Long appUserId) {
        return jpaRepository.findByAppUserIdWithRelations(appUserId);
    }

    @Override
    public List<Application> findByStatus(ApplicationStatus status) {
        return jpaRepository.findByStatusWithRelations(status);
    }
}
