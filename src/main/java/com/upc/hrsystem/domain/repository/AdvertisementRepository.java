package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.Advertisement;

import java.util.List;
import java.util.Optional;

public interface AdvertisementRepository {
    Advertisement save(Advertisement advertisement);
    Optional<Advertisement> findById(Long id);
    List<Advertisement> findAll();
    void deleteById(Long id);
    List<Advertisement> findByStatus(Boolean status);
    List<Advertisement> findByRecruiterId(Long recruiterId);
    List<Advertisement> findByCategoryId(Long categoryId);
    List<Advertisement> findByLocationId(Long locationId);
    List<Advertisement> findByJobType(com.upc.hrsystem.domain.enums.JobType jobType);
}

