package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.AdvertisementAppUser;
import com.upc.hrsystem.domain.repository.AdvertisementAppUserRepository;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaAdvertisementAppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AdvertisementAppUserRepositoryImpl implements AdvertisementAppUserRepository {

    private final JpaAdvertisementAppUserRepository jpaRepository;

    @Override
    public AdvertisementAppUser save(AdvertisementAppUser advertisementAppUser) {
        return jpaRepository.save(advertisementAppUser);
    }

    @Override
    public Optional<AdvertisementAppUser> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<AdvertisementAppUser> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<AdvertisementAppUser> findByAdvertisementId(Long advertisementId) {
        return jpaRepository.findByAdvertisementId(advertisementId);
    }

    @Override
    public List<AdvertisementAppUser> findByAppUserId(Long appUserId) {
        return jpaRepository.findByAppUserId(appUserId);
    }

    @Override
    public List<AdvertisementAppUser> findByStatus(com.upc.hrsystem.domain.enums.AdvertisementAppUserStatus status) {
        return jpaRepository.findByStatus(status);
    }
}

