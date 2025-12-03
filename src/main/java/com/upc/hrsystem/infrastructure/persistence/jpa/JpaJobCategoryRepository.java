package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.infrastructure.DTOs.JobCategory.JobCategoryFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JpaJobCategoryRepository extends JpaRepository<JobCategory, Long> {
    boolean existsByName(String name);

    @Query("SELECT l FROM JobCategory l WHERE " +
            "(:#{#filter.name} IS NULL OR LOWER(l.name) LIKE LOWER(CONCAT('%', :#{#filter.name}, '%'))) AND " +
            "(:#{#filter.active} IS NULL OR l.active = :#{#filter.active})")
    List<JobCategory> findAll(@Param("filter") JobCategoryFilter filter);

    boolean findByActive(boolean isActive) ;
}
