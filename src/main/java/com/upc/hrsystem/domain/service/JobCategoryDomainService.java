package com.upc.hrsystem.domain.service;

import com.upc.hrsystem.infrastructure.persistence.jpa.JpaJobCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JobCategoryDomainService {

    private final JpaJobCategoryRepository jpaRepository;
    public void validateName(String name) {
        if(name == null || name.isEmpty()){
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if(jpaRepository.existsByName(name)){
            throw new IllegalArgumentException("Name already exists");
        }
    }
}
