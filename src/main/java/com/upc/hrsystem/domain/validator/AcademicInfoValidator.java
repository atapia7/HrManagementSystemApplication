package com.upc.hrsystem.domain.validator;

import com.upc.hrsystem.domain.exception.ValidationException;
import com.upc.hrsystem.domain.repository.AcademicInfoRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AcademicInfoValidator {

    private final AcademicInfoRepository repository;
    private final AppUserRepository appUserRepository;

    public void validateUniqueDegreePerInstitution(Long appUserId, String degree, String institutionName) {

        if (appUserId == null || degree == null || institutionName == null) {
            return;
        }
        
        var user = appUserRepository.findById(appUserId);
        if (user.isEmpty()) {
            throw new ValidationException("User not found with id: " + appUserId);
        }

        if (repository.existsByAppUserIdAndDegree(appUserId, degree)) {
            throw new ValidationException(
                    String.format("El usuario ya tiene registrado el título '%s' de la institución '%s'.",
                            degree, institutionName)
            );
        }
    }

    public void validateAcademicInfoUniqueness(Long appUserId, String degree, String institutionName) {
        validateUniqueDegreePerInstitution(appUserId, degree, institutionName);
    }
}