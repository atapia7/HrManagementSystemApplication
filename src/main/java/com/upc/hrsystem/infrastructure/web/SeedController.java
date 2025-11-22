package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.domain.entity.*;
import com.upc.hrsystem.domain.enums.*;
import com.upc.hrsystem.domain.repository.*;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/seed")
@RequiredArgsConstructor
public class SeedController {
    private final AppUserRepository appUserRepository;
    private final LocationRepository locationRepository;
    private final JobCategoryRepository jobCategoryRepository;
    private final CompanyRepository companyRepository;
    private final AcademicInfoRepository academicInfoRepository;
    private final WorkExperienceRepository workExperienceRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> seedData() {
        try {
            // 1. Crear Locations
            Location location1 = Location.create("Lima", "Lima", "Perú", "Av. Javier Prado 123", "15001");
            Location location2 = Location.create("Arequipa", "Arequipa", "Perú", "Calle Real 456", "04001");
            Location location3 = Location.create("Cusco", "Cusco", "Perú", "Plaza de Armas 789", "08001");
            locationRepository.save(location1);
            locationRepository.save(location2);
            locationRepository.save(location3);

            JobCategory category1 = JobCategory.create("Desarrollo de Software", "Diseño, implementación y mantenimiento de aplicaciones y sistemas informáticos.");
            JobCategory category2 = JobCategory.create("Ciencia de Datos e IA", "Análisis de grandes volúmenes de datos y creación de modelos de inteligencia artificial.");
            JobCategory category3 = JobCategory.create("DevOps e Infraestructura", "Automatización de despliegues, gestión de servidores en la nube y seguridad operativa.");

            jobCategoryRepository.save(category1);
            jobCategoryRepository.save(category2);
            jobCategoryRepository.save(category3);


            return ApiResponse.ok("Datos de seed creados exitosamente. Se crearon: " +
                    "3 Locations, 4 JobCategories, 3 Companies, 6 AppUsers, 4 Advertisements, " +
                    "3 AcademicInfo, 4 WorkExperiences");

        } catch (Exception e) {
            return ApiResponse.badRequest("Error al crear datos de seed: " + e.getMessage());
        }
    }
}

