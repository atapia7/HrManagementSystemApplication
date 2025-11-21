package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.Advertisement;
import com.upc.hrsystem.domain.repository.AdvertisementRepository;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaAdvertisementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AdvertisementRepositoryImpl implements AdvertisementRepository {

    private final JpaAdvertisementRepository jpaRepository;

    @Override
    public Advertisement save(Advertisement advertisement) {
        return jpaRepository.save(advertisement);
    }

    @Override
    public Optional<Advertisement> findById(Long id) {
        return jpaRepository.findByIdWithRelations(id);
    }

    @Override
    public List<Advertisement> findAll() {
        return jpaRepository.findAllWithRelations();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<Advertisement> findByStatus(Boolean status) {
        return jpaRepository.findByStatusWithRelations(status);
    }

    @Override
    public List<Advertisement> findByRecruiterId(Long recruiterId) {
        return jpaRepository.findByRecruiterIdWithRelations(recruiterId);
    }

    @Override
    public List<Advertisement> findByCategoryId(Long categoryId) {
        return jpaRepository.findByCategoryIdWithRelations(categoryId);
    }

    @Override
    public List<Advertisement> findByLocationId(Long locationId) {
        return jpaRepository.findByLocationIdWithRelations(locationId);
    }

    @Override
    public List<Advertisement> findByJobType(com.upc.hrsystem.domain.enums.JobType jobType) {
        return jpaRepository.findByJobTypeWithRelations(jobType);
    }
}

