package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.infrastructure.DTOs.JobCategory.JobCategoryFilter;
import org.springframework.data.repository.query.Param;

import java.util.*;

public interface JobCategoryRepository {
    JobCategory save(JobCategory category);
    Optional<JobCategory> findById(Long id);

    List<JobCategory> findAll(JobCategoryFilter filter);
    void deleteById(Long id);
    boolean existsByName(String name);
    boolean findByisActive(boolean isActive);
}
