package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.JobOffer;
import com.upc.hrsystem.domain.enums.OfferStatus;
import com.upc.hrsystem.domain.repository.JobOfferRepository;
import com.upc.hrsystem.infrastructure.DTOs.JobOffer.JobOfferFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaJobOfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JobOfferRepositoryImpl implements JobOfferRepository {

    private final JpaJobOfferRepository jpaRepository;

    @Override
    public JobOffer save(JobOffer jobOffer) {
        return jpaRepository.save(jobOffer);
    }

    @Override
    public Optional<JobOffer> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<JobOffer> findAll(JobOfferFilter filter) {
        return jpaRepository.findAll(filter);
    }

    @Override
    public List<JobOffer> findByApplicationId(Long applicationId) {
        return jpaRepository.findByApplicationIdWithRelations(applicationId);
    }

    @Override
    public List<JobOffer> findByStatus(OfferStatus status) {
        return jpaRepository.findByStatusOrderByCreatedDateDesc(status);
    }

    @Override
    public List<JobOffer> findByOfferedByUserId(Long userId) {
        return jpaRepository.findByOfferedByUserId(userId);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
