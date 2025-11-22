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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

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
    private final ApplicationRepository applicationRepository;
    private final HiringTeamRepository hiringTeamRepository;
    private final JobPostingRepository jobPostingRepository;
    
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

            // 2. Crear JobCategories
            JobCategory category1 = JobCategory.create("Desarrollo de Software", "Diseño, implementación y mantenimiento de aplicaciones y sistemas informáticos.");
            JobCategory category2 = JobCategory.create("Ciencia de Datos e IA", "Análisis de grandes volúmenes de datos y creación de modelos de inteligencia artificial.");
            JobCategory category3 = JobCategory.create("DevOps e Infraestructura", "Automatización de despliegues, gestión de servidores en la nube y seguridad operativa.");

            jobCategoryRepository.save(category1);
            jobCategoryRepository.save(category2);
            jobCategoryRepository.save(category3);

            // 3. Crear Companies
            Company company1 = Company.create(
                    "Tech Solutions S.A.",
                    "Empresa líder en soluciones tecnológicas",
                    "www.techsolutions.com",
                    "987654321",
                    "contacto@techsolutions.com",
                    "av sdsdl lsd",
                    IndustryType.INFORMATION_TECHNOLOGY,
                    44,
                    11,
                    "/log/assa/asa.png"
            );
            
            Company company2 = Company.create(
                    "Financial Corp",
                    "Servicios financieros innovadores",
                    "www.financialcorp.com",
                    "987654322",
                    "info@financialcorp.com",
                    "av sdsdsdsd",
                    IndustryType.FINANCE,
                    12,
                    1,
                    "/log/assa/asa.png"
            );
            
            Company company3 = Company.create(
                    "Health Plus",
                    "Soluciones de salud digital",
                    "www.healthplus.com",
                    "987654323",
                    "contact@healthplus.com","av asasasasas",
                    IndustryType.HEALTHCARE,12,1,"/log/assa/asa.png"
            );

            companyRepository.save(company1);
            companyRepository.save(company2);
            companyRepository.save(company3);

            // 4. Crear AppUsers
            AppUser user1 = AppUser.create(
                    "Juan",
                    "Pérez",
                    Gender.MALE,
                    LocalDate.of(1990, 5, 15),
                    "12345678",
                    "juan.perez",
                    "password123",
                    "juan.perez@email.com",
                    "987654001",
                    "Av. Principal 123, Lima",
                    Set.of(Role.ADMIN)
            );

            AppUser user2 = AppUser.create(
                    "María",
                    "García",
                    Gender.FEMALE,
                    LocalDate.of(1992, 8, 20),
                    "87654321",
                    "maria.garcia",
                    "password123",
                    "maria.garcia@email.com",
                    "987654002",
                    "Calle Secundaria 456, Lima",
                    Set.of(Role.APPLICANT)
            );

            AppUser user3 = AppUser.create(
                    "Carlos",
                    "López",
                    Gender.MALE,
                    LocalDate.of(1988, 3, 10),
                    "11223344",
                    "carlos.lopez",
                    "password123",
                    "carlos.lopez@email.com",
                    "987654003",
                    "Jr. Terciaria 789, Arequipa",
                    Set.of(Role.RECRUITER, Role.ADMIN)
            );

            AppUser user4 = AppUser.create(
                    "Ana",
                    "Martínez",
                    Gender.FEMALE,
                    LocalDate.of(1995, 11, 25),
                    "55667788",
                    "ana.martinez",
                    "password123",
                    "ana.martinez@email.com",
                    "987654004",
                    "Av. Los Pinos 321, Cusco",
                    Set.of(Role.APPLICANT)
            );

            appUserRepository.save(user1);
            appUserRepository.save(user2);
            appUserRepository.save(user3);
            appUserRepository.save(user4);

            // 5. Crear AcademicInfo
            AcademicInfo academic1 = AcademicInfo.create(
                    user1,
                    "Universidad Nacional Mayor de San Marcos",
                    "Ingeniería de Sistemas",
                    "Ingeniería de Software",
                    EducationLevel.BACHELOR,
                    LocalDate.of(2008, 3, 1),
                    LocalDate.of(2013, 12, 20),
                    false,
                    "Graduado con honores en desarrollo de software",
                    "Mejor proyecto de tesis 2013",
                    "16.5"
            );

            AcademicInfo academic2 = AcademicInfo.create(
                    user2,
                    "Pontificia Universidad Católica del Perú",
                    "Maestría en Ciencia de Datos",
                    "Data Science",
                    EducationLevel.MASTER,
                    LocalDate.of(2014, 3, 1),
                    LocalDate.of(2016, 12, 15),
                    false,
                    "Especialización en Machine Learning",
                    "Publicación en conferencia internacional",
                    "17.2"
            );

            AcademicInfo academic3 = AcademicInfo.create(
                    user4,
                    "Universidad de Piura",
                    "Ingeniería Industrial",
                    "Gestión de Operaciones",
                    EducationLevel.BACHELOR,
                    LocalDate.of(2013, 3, 1),
                    null,
                    true,
                    "Actualmente cursando últimos ciclos",
                    null,
                    "15.8"
            );

            academicInfoRepository.save(academic1);
            academicInfoRepository.save(academic2);
            academicInfoRepository.save(academic3);

            // 6. Crear HiringTeams
            HiringTeam team1 = HiringTeam.create(
                    "Tech Recruitment Team",
                    "Equipo dedicado al reclutamiento de desarrolladores",
                    company1,
                    user3, // Carlos como líder
                    5,
                    "recruitment@techsolutions.com",
                    user3
            );

            HiringTeam team2 = HiringTeam.create(
                    "Finance Talent Team",
                    "Equipo especializado en perfiles financieros",
                    company2,
                    user3,
                    3,
                    "talent@financialcorp.com",
                    user3
            );

            hiringTeamRepository.save(team1);
            hiringTeamRepository.save(team2);

            // 7. Crear JobPostings (necesarios para Applications)
            JobPosting jobPosting1 = JobPosting.create(
                    "Desarrollador Full Stack Senior",
                    "Buscamos desarrollador con experiencia en Java y React",
                    "5 años exp",
                    "asasa",
                    "asasasa",
                    category1,
                    location1,
                    EmploymentType.FULL_TIME,
                    ExperienceLevel.SENIOR,
                    EducationLevel.BACHELOR,
                    new BigDecimal("1555.99"),
                    new BigDecimal("2000.00"),
                    SalaryPeriod.ANNUALLY,
                    1,
                    LocalDate.now().plusMonths(2),
                    user1,
                    company1,
                    team1
            );



            JobPosting jobPosting2 = JobPosting.create(
                    "Desarrollador .net Stack Senior",
                    "Buscamos desarrollador con experiencia en .net y React",
                    "5 años exp",
                    "nada",
                    "nada",
                    category1,
                    location1,
                    EmploymentType.VOLUNTEER,
                    ExperienceLevel.SENIOR,
                    EducationLevel.BACHELOR,
                    new BigDecimal("1555.99"),
                    new BigDecimal("2100.00"),
                    SalaryPeriod.ANNUALLY,
                    2,
                    LocalDate.now().plusMonths(2),
                    user2,
                    company2,
                    team2
            );

            JobPosting jobPosting3 = JobPosting.create(
                    "Desarrollador .net Stack Senior",
                    "Buscamos desarrollador con experiencia en .net y React",
                    "5 años exp",
                    "nada",
                    "nada",
                    category1,
                    location1,
                    EmploymentType.FREELANCE,
                    ExperienceLevel.SENIOR,
                    EducationLevel.BACHELOR,
                    new BigDecimal("1111.99"),
                    new BigDecimal("2100.00"),
                    SalaryPeriod.ANNUALLY,
                    3,
                    LocalDate.now().plusMonths(2),
                    user2,
                    company2,
                    team2
            );

            jobPostingRepository.save(jobPosting1);
            jobPostingRepository.save(jobPosting2);
            jobPostingRepository.save(jobPosting3);

            // 8. Crear Applications
            Application application1 = Application.create(
                    jobPosting1,
                    user1,
                    ApplicationSource.COMPANY_WEBSITE,
                    "Estimados señores, adjunto mi CV para la posición de Desarrollador Full Stack...",
                    "/cv/juan_perez_cv.pdf",
                    5
            );
            application1.setMatchingScore(85);

            Application application2 = Application.create(
                    jobPosting2,
                    user2,
                    ApplicationSource.SOCIAL_MEDIA,
                    "Me interesa mucho la posición de Data Scientist...",
                    "/cv/maria_garcia_cv.pdf",
                    3
            );
            application2.setMatchingScore(92);

            Application application3 = Application.create(
                    jobPosting1,
                    user4,
                    ApplicationSource.REFERRAL,
                    "Referido por un empleado actual de la empresa...",
                    "/cv/ana_martinez_cv.pdf",
                    2
            );
            application3.setMatchingScore(78);

            applicationRepository.save(application1);
            applicationRepository.save(application2);
            applicationRepository.save(application3);

            return ApiResponse.ok("Datos de seed creados exitosamente. Se crearon: 3 Locations, 3 JobCategories, 3 Companies, 4 AppUsers, " +
                    "3 AcademicInfo, 2 HiringTeams, 2 JobPostings, 3 Applications");

        } catch (Exception e) {
            return ApiResponse.badRequest("Error al crear datos de seed: " + e.getMessage());
        }
    }
}
