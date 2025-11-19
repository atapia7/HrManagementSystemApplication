package com.upc.hrsystem.domain.service;

import com.upc.hrsystem.domain.repository.AcademicInfoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AcademicInfoDomainService {

    private final AcademicInfoRepository repository;

    public void validateUniqueDegreePerInstitution(Long appUserId, String degree, String institutionName) {

        if (appUserId == null || degree == null || institutionName == null) {
            return;
        }

        if (repository.existsByAppUserIdAndDegree(appUserId, degree)) {
            throw new IllegalArgumentException(
                    String.format("El usuario ya tiene registrado el título '%s' de la institución '%s'.",
                            degree, institutionName)
            );
        }
    }

    public void validateAcademicInfoUniqueness(Long appUserId, String degree, String institutionName) {
        validateUniqueDegreePerInstitution(appUserId, degree, institutionName);
    }
}