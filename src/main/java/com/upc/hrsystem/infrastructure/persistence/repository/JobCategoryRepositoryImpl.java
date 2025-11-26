package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import com.upc.hrsystem.infrastructure.DTOs.JobCategory.JobCategoryFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaJobCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@RequiredArgsConstructor
public class JobCategoryRepositoryImpl  implements JobCategoryRepository {

    private final JpaJobCategoryRepository jpaRepository;

    @Override
    public JobCategory save(JobCategory category) {
        return jpaRepository.save(category);
    }

    @Override
    public Optional<JobCategory> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<JobCategory> findAll(JobCategoryFilter filter) {
        return jpaRepository.findAll(filter);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return jpaRepository.existsByName(name);
    }

    @Override
    public boolean findByisActive(boolean isActive) {
        return jpaRepository.findByisActive(isActive);
    }
}
