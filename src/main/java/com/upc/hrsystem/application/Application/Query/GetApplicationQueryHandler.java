package com.upc.hrsystem.application.Application.Query;

import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.domain.repository.ApplicationRepository;
import com.upc.hrsystem.infrastructure.DTOs.Application.ApplicationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetApplicationQueryHandler {
    private final ApplicationRepository repository;

    @Transactional(readOnly = true)
    public Optional<Application> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Application> findByJobPostingId(Long jobPostingId) {
        return repository.findByJobPostingId(jobPostingId);
    }

    @Transactional(readOnly = true)
    public List<Application> findByAppUserId(Long appUserId) {
        return repository.findByAppUserId(appUserId);
    }

    @Transactional(readOnly = true)
    public List<Application> findByStatus(ApplicationStatus status) {
        return repository.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<Application> findAll(ApplicationFilter filter) {
        return repository.findAll(filter);
    }
}
