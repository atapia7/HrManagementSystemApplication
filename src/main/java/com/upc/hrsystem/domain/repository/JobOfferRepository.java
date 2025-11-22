package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.JobOffer;
import com.upc.hrsystem.domain.enums.OfferStatus;
import com.upc.hrsystem.infrastructure.DTOs.JobOffer.JobOfferFilter;

import java.util.List;
import java.util.Optional;

public interface JobOfferRepository {
    JobOffer save(JobOffer jobOffer);
    Optional<JobOffer> findById(Long id);
    List<JobOffer> findAll(JobOfferFilter filter);
    List<JobOffer> findByApplicationId(Long applicationId);
    List<JobOffer> findByStatus(OfferStatus status);
    List<JobOffer> findByOfferedByUserId(Long userId);
    void deleteById(Long id);
}
