package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.AdvertisementAppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaAdvertisementAppUserRepository extends JpaRepository<AdvertisementAppUser, Long> {
    List<AdvertisementAppUser> findByAdvertisementId(Long advertisementId);
    List<AdvertisementAppUser> findByAppUserId(Long appUserId);
    List<AdvertisementAppUser> findByStatus(com.upc.hrsystem.domain.enums.AdvertisementAppUserStatus status);
}

