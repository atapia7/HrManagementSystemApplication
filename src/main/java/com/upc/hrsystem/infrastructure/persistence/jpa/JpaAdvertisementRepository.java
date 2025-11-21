package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Advertisement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaAdvertisementRepository extends JpaRepository<Advertisement, Long> {
    List<Advertisement> findByStatus(Boolean status);
    List<Advertisement> findByRecruiterId(Long recruiterId);
    List<Advertisement> findByCategoryId(Long categoryId);
    List<Advertisement> findByLocationId(Long locationId);
    List<Advertisement> findByJobType(com.upc.hrsystem.domain.enums.JobType jobType);
}

