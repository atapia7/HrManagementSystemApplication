package com.upc.hrsystem.domain.validator;

import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JobCategoryValidator {

    private final JobCategoryRepository repository;

    public void validateName(String name) {
        if(name == null || name.isEmpty()){
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if(repository.existsByName(name)){
            throw new IllegalArgumentException("Name already exists");
        }
    }
}
