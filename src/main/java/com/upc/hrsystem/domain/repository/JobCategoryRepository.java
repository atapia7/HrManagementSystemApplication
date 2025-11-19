package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.JobCategory;

import java.util.*;

public interface JobCategoryRepository {
    JobCategory save(JobCategory category);
    Optional<JobCategory> findById(Long id);
    List<JobCategory> findAll();
    void deleteById(Long id);
    boolean existsByName(String name);
}
