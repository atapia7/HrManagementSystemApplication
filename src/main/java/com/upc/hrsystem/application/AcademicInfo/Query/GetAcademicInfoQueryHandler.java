package com.upc.hrsystem.application.AcademicInfo.Query;

import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.domain.repository.AcademicInfoRepository;
import com.upc.hrsystem.infrastructure.DTOs.AcademicInfo.AcademicInfoFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetAcademicInfoQueryHandler {
    private final AcademicInfoRepository repository;

    @Transactional(readOnly = true)
    public Optional<AcademicInfo> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<AcademicInfo> findByAppUserId(Long appUserId) {
        return repository.findByAppUserId(appUserId);
    }

    @Transactional(readOnly = true)
    public List<AcademicInfo> findAll(AcademicInfoFilter filter) {
        if (filter.getDegree() != null && filter.getDegree().equals("string")) {
            filter.setDegree("");
        }
        if (filter.getInstitutionName() != null && filter.getInstitutionName().equals("string")) {
            filter.setInstitutionName("");
        }
        return repository.findAll(filter);
    }
}
