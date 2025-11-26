package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.infrastructure.DTOs.AcademicInfo.AcademicInfoFilter;

import java.util.List;
import java.util.Optional;

public interface AcademicInfoRepository {
        AcademicInfo save(AcademicInfo location);
        Optional<AcademicInfo> findById(Long id);
        List<AcademicInfo> findAll(AcademicInfoFilter filter);
        void deleteById(Long id);
        List<AcademicInfo> findByAppUserId(Long appUserId);
        boolean existsByAppUserIdAndDegree(Long appUserId, String degree);
        Optional<AcademicInfo> findByDegreeAndInstitutionName(String degree, String institutionName);
        List<AcademicInfo> findByIsCompleted(boolean isCompleted);
}
