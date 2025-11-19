package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.AcademicInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaAcademicInfoRepository extends JpaRepository<AcademicInfo, Long> {

        AcademicInfo save(AcademicInfo location);
        Optional<AcademicInfo> findById(Long id);
        List<AcademicInfo> findAll();
        void deleteById(Long id);
        List<AcademicInfo> findByAppUserId(Long appUserId);
        boolean existsByAppUserIdAndDegree(Long appUserId, String degree);
        Optional<AcademicInfo> findByDegreeAndInstitutionName(String degree, String institutionName);
        List<AcademicInfo> findByIsCompleted(boolean isCompleted);

}
