package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.WorkExperience;
import com.upc.hrsystem.infrastructure.DTOs.WorkExperience.WorkExperienceFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaWorkExperienceRepository extends JpaRepository<WorkExperience, Long> {
    
    @Query("SELECT DISTINCT we FROM WorkExperience we " +
            "LEFT JOIN FETCH we.appUser " +
            "LEFT JOIN FETCH we.skillsUsed " +
            "WHERE we.appUser.id = :appUserId " +
            "ORDER BY we.startDate DESC")
    List<WorkExperience> findByAppUserId(@Param("appUserId") Long appUserId);
    
    @Query("SELECT DISTINCT we FROM WorkExperience we " +
            "LEFT JOIN FETCH we.appUser " +
            "LEFT JOIN FETCH we.skillsUsed " +
            "WHERE we.isCurrentJob = :isCurrentJob " +
            "ORDER BY we.startDate DESC")
    List<WorkExperience> findByIsCurrentJob(@Param("isCurrentJob") Boolean isCurrentJob);
    
    @Query("SELECT DISTINCT we FROM WorkExperience we " +
            "LEFT JOIN FETCH we.appUser " +
            "LEFT JOIN FETCH we.skillsUsed " +
            "WHERE we.companyName = :companyName " +
            "ORDER BY we.startDate DESC")
    List<WorkExperience> findByCompanyName(@Param("companyName") String companyName);

    @Query("SELECT DISTINCT we FROM WorkExperience we " +
            "LEFT JOIN FETCH we.appUser " +
            "LEFT JOIN FETCH we.skillsUsed " +
            "WHERE (:#{#filter.appUserId} IS NULL OR we.appUser.id = :#{#filter.appUserId}) AND " +
            "(:#{#filter.companyName} IS NULL OR LOWER(we.companyName) LIKE LOWER(CONCAT('%', :#{#filter.companyName}, '%'))) AND " +
            "(:#{#filter.employmentType} IS NULL OR we.employmentType = :#{#filter.employmentType}) AND " +
            "(:#{#filter.industryType} IS NULL OR we.industryType = :#{#filter.industryType}) AND " +
            "(:#{#filter.isCurrentJob} IS NULL OR we.isCurrentJob = :#{#filter.isCurrentJob}) " +
            "ORDER BY we.startDate DESC")
    List<WorkExperience> findAllFiltered(@Param("filter") WorkExperienceFilter filter);
}
