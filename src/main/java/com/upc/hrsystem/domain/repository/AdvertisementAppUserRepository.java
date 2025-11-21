package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.AdvertisementAppUser;

import java.util.List;
import java.util.Optional;

public interface AdvertisementAppUserRepository {
    Application save(Application advertisementAppUser);
    Optional<AdvertisementAppUser> findById(Long id);
    List<AdvertisementAppUser> findAll();
    void deleteById(Long id);
    List<AdvertisementAppUser> findByAdvertisementId(Long advertisementId);
    List<AdvertisementAppUser> findByAppUserId(Long appUserId);
    List<AdvertisementAppUser> findByStatus(com.upc.hrsystem.domain.enums.AdvertisementAppUserStatus status);
}

