package com.upc.hrsystem.application.JobOffer.Query;

import com.upc.hrsystem.domain.entity.JobOffer;
import com.upc.hrsystem.domain.enums.OfferStatus;
import com.upc.hrsystem.domain.repository.JobOfferRepository;
import com.upc.hrsystem.infrastructure.DTOs.JobOffer.JobOfferFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetJobOfferQueryHandler {
    private final JobOfferRepository repository;

    @Transactional(readOnly = true)
    public Optional<JobOffer> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<JobOffer> findByApplicationId(Long applicationId) {
        return repository.findByApplicationId(applicationId);
    }

    @Transactional(readOnly = true)
    public List<JobOffer> findByStatus(OfferStatus status) {
        return repository.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<JobOffer> findByOfferedByUserId(Long userId) {
        return repository.findByOfferedByUserId(userId);
    }

    @Transactional(readOnly = true)
    public List<JobOffer> findAll(JobOfferFilter filter) {
        return repository.findAll(filter);
    }
}
