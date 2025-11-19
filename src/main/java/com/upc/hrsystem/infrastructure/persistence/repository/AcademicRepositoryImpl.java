package com.upc.hrsystem.infrastructure.persistence.repository; // O .persistence

import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.domain.repository.AcademicInfoRepository;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaAcademicInfoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AcademicRepositoryImpl implements AcademicInfoRepository {

    private final JpaAcademicInfoRepository jpaRepository;

    @Override
    public AcademicInfo save(AcademicInfo location) {
        return jpaRepository.save(location);
    }

    @Override
    public Optional<AcademicInfo> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<AcademicInfo> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<AcademicInfo> findByAppUserId(Long appUserId) {
        return jpaRepository.findByAppUserId(appUserId);
    }

    @Override
    public boolean existsByAppUserIdAndDegree(Long appUserId, String degree) {
        boolean exist = jpaRepository.existsByAppUserIdAndDegree(appUserId, degree);
        if(exist){
            return true;
        }
        return false;
    }

    @Override
    public Optional<AcademicInfo> findByDegreeAndInstitutionName(String degree, String institutionName) {
        return jpaRepository.findByDegreeAndInstitutionName(degree, institutionName);
    }

    @Override
    public List<AcademicInfo> findByIsCompleted(boolean isCompleted) {
        return jpaRepository.findByIsCompleted(isCompleted);
    }


}