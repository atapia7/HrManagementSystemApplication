package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.infrastructure.DTOs.AcademicInfo.AcademicInfoFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaAcademicInfoRepository extends JpaRepository<AcademicInfo, Long> {

        List<AcademicInfo> findByAppUserId(Long appUserId);
        boolean existsByAppUserIdAndDegree(Long appUserId, String degree);
        Optional<AcademicInfo> findByDegreeAndInstitutionName(String degree, String institutionName);
        List<AcademicInfo> findByIsCompleted(boolean isCompleted);

        @Query("SELECT a FROM AcademicInfo a WHERE " +
                "(:#{#filter.appUserId} IS NULL OR a.appUser.id = :#{#filter.appUserId}) AND " +
                "(:#{#filter.degree} IS NULL OR :#{#filter.degree} = '' OR LOWER(a.degree) LIKE LOWER(CONCAT('%', :#{#filter.degree}, '%'))) AND " +
                "(:#{#filter.institutionName} IS NULL OR :#{#filter.institutionName} = '' OR LOWER(a.institutionName) LIKE LOWER(CONCAT('%', :#{#filter.institutionName}, '%'))) AND " +
                "(:#{#filter.educationLevel} IS NULL OR a.educationLevel = :#{#filter.educationLevel}) AND " +
                "(:#{#filter.isCompleted} IS NULL OR a.isCompleted = :#{#filter.isCompleted}) AND " +
                "(:#{#filter.isCurrentlyEnrolled} IS NULL OR a.isCurrentlyEnrolled = :#{#filter.isCurrentlyEnrolled})")
        List<AcademicInfo> findAll(@Param("filter") AcademicInfoFilter filter);
}
