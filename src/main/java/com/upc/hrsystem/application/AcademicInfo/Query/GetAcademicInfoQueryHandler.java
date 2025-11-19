package com.upc.hrsystem.application.AcademicInfo.Query;

import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.domain.repository.AcademicInfoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
@Transactional()
@RequiredArgsConstructor
public class GetAcademicInfoQueryHandler {
    private AcademicInfoRepository academicInfo;

    public Optional<AcademicInfo> findById(Long id){
        return academicInfo.findById(id);
    }
    public List<AcademicInfo> findAll(){
        return academicInfo.findAll();
    }
    public List<AcademicInfo> findByAppUserId(Long appUserId){
        return academicInfo.findByAppUserId(appUserId);
    }

    boolean existsByAppUserIdAndDegree(Long appUserId, String degree){
        return academicInfo.existsByAppUserIdAndDegree(appUserId, degree);
    }
    public Optional<AcademicInfo> findByDegreeAndInstitutionName(String degree, String institutionName){
        return academicInfo.findByDegreeAndInstitutionName(degree, institutionName);
    }
    public List<AcademicInfo> findByIsCompleted(boolean isCompleted){
        return academicInfo.findByIsCompleted(isCompleted);
    }


}
