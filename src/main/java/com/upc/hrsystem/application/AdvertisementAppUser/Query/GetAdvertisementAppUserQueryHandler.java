package com.upc.hrsystem.application.AdvertisementAppUser.Query;

import com.upc.hrsystem.domain.entity.AdvertisementAppUser;
import com.upc.hrsystem.domain.repository.AdvertisementAppUserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class GetAdvertisementAppUserQueryHandler {
    private final AdvertisementAppUserRepository repository;

    public Optional<AdvertisementAppUser> findById(Long id) {
        return repository.findById(id);
    }

    public List<AdvertisementAppUser> findAll() {
        return repository.findAll();
    }

    public List<AdvertisementAppUser> findByAdvertisementId(Long advertisementId) {
        return repository.findByAdvertisementId(advertisementId);
    }

    public List<AdvertisementAppUser> findByAppUserId(Long appUserId) {
        return repository.findByAppUserId(appUserId);
    }

    public List<AdvertisementAppUser> findByStatus(com.upc.hrsystem.domain.enums.AdvertisementAppUserStatus status) {
        return repository.findByStatus(status);
    }
}

