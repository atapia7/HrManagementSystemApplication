package com.upc.hrsystem.application.Advertisement.Query;

import com.upc.hrsystem.domain.entity.Advertisement;
import com.upc.hrsystem.domain.repository.AdvertisementRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class GetAdvertisementQueryHandler {
    private final AdvertisementRepository repository;

    public Optional<Advertisement> findById(Long id) {
        return repository.findById(id);
    }

    public List<Advertisement> findAll() {
        return repository.findAll();
    }

    public List<Advertisement> findByStatus(Boolean status) {
        return repository.findByStatus(status);
    }

    public List<Advertisement> findByRecruiterId(Long recruiterId) {
        return repository.findByRecruiterId(recruiterId);
    }

    public List<Advertisement> findByCategoryId(Long categoryId) {
        return repository.findByCategoryId(categoryId);
    }

    public List<Advertisement> findByLocationId(Long locationId) {
        return repository.findByLocationId(locationId);
    }

    public List<Advertisement> findByJobType(com.upc.hrsystem.domain.enums.JobType jobType) {
        return repository.findByJobType(jobType);
    }
}

