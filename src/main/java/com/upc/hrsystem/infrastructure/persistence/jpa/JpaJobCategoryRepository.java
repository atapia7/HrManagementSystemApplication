package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.JobCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaJobCategoryRepository extends JpaRepository<JobCategory, Long> {
    boolean existsByName(String name);
}
