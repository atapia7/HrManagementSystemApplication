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
    private final AdvertisementRepository advertisementRepository;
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

            // 2. Crear JobCategories
            JobCategory category1 = JobCategory.create("Desarrollo de Software");
            JobCategory category2 = JobCategory.create("Recursos Humanos");
            JobCategory category3 = JobCategory.create("Marketing");
            JobCategory category4 = JobCategory.create("Ventas");
            jobCategoryRepository.save(category1);
            jobCategoryRepository.save(category2);
            jobCategoryRepository.save(category3);
            jobCategoryRepository.save(category4);

            // 3. Crear Companies
            Company company1 = Company.create(
                    "Tech Solutions Perú",
                    "Empresa líder en desarrollo de software y soluciones tecnológicas",
                    "https://www.techsolutions.pe",
                    "+51 1 2345678",
                    "contacto@techsolutions.pe",
                    "Av. Javier Prado 123, San Isidro",
                    "Tecnología",
                    150,
                    true,
                    "/logos/techsolutions.png"
            );
            Company company2 = Company.create(
                    "HR Consulting Group",
                    "Consultoría especializada en recursos humanos y reclutamiento",
                    "https://www.hrconsulting.pe",
                    "+51 1 8765432",
                    "info@hrconsulting.pe",
                    "Calle Real 456, Miraflores",
                    "Consultoría",
                    80,
                    true,
                    "/logos/hrconsulting.png"
            );
            Company company3 = Company.create(
                    "Digital Marketing Pro",
                    "Agencia de marketing digital y publicidad online",
                    "https://www.digitalmarketing.pe",
                    "+51 1 1122334",
                    "hello@digitalmarketing.pe",
                    "Plaza de Armas 789, Centro",
                    "Marketing",
                    45,
                    true,
                    "/logos/digitalmarketing.png"
            );
            companyRepository.save(company1);
            companyRepository.save(company2);
            companyRepository.save(company3);

            // 4. Crear AppUsers (con diferentes roles)
            AppUser admin = AppUser.create(
                    "Admin",
                    "Sistema",
                    Gender.MALE,
                    LocalDate.of(1990, 1, 1),
                    "12345678",
                    "admin",
                    "admin123",
                    "admin@hrsystem.com",
                    "+51 999999999",
                    "Av. Principal 100"
            );
            admin.setRole(Role.ADMIN);
            appUserRepository.save(admin);

            AppUser recruiter1 = AppUser.create(
                    "Juan",
                    "Pérez",
                    Gender.MALE,
                    LocalDate.of(1985, 5, 15),
                    "87654321",
                    "juan.perez",
                    "recruiter123",
                    "juan.perez@hrsystem.com",
                    "+51 987654321",
                    "Av. Los Olivos 200"
            );
            recruiter1.setRole(Role.RECRUITER);
            appUserRepository.save(recruiter1);

            AppUser recruiter2 = AppUser.create(
                    "María",
                    "García",
                    Gender.FEMALE,
                    LocalDate.of(1992, 8, 20),
                    "11223344",
                    "maria.garcia",
                    "recruiter123",
                    "maria.garcia@hrsystem.com",
                    "+51 987654322",
                    "Calle Las Flores 300"
            );
            recruiter2.setRole(Role.RECRUITER);
            appUserRepository.save(recruiter2);

            AppUser applicant1 = AppUser.create(
                    "Carlos",
                    "Rodríguez",
                    Gender.MALE,
                    LocalDate.of(1995, 3, 10),
                    "55667788",
                    "carlos.rodriguez",
                    "applicant123",
                    "carlos.rodriguez@email.com",
                    "+51 987654323",
                    "Jr. Los Pinos 400"
            );
            applicant1.setRole(Role.APPLICANT);
            appUserRepository.save(applicant1);

            AppUser applicant2 = AppUser.create(
                    "Ana",
                    "Martínez",
                    Gender.FEMALE,
                    LocalDate.of(1998, 7, 25),
                    "99887766",
                    "ana.martinez",
                    "applicant123",
                    "ana.martinez@email.com",
                    "+51 987654324",
                    "Av. Las Palmas 500"
            );
            applicant2.setRole(Role.APPLICANT);
            appUserRepository.save(applicant2);

            AppUser member1 = AppUser.create(
                    "Luis",
                    "Fernández",
                    Gender.MALE,
                    LocalDate.of(1993, 11, 5),
                    "44332211",
                    "luis.fernandez",
                    "member123",
                    "luis.fernandez@email.com",
                    "+51 987654325",
                    "Calle Los Robles 600"
            );
            member1.setRole(Role.MEMBER);
            appUserRepository.save(member1);

            // 5. Crear Advertisements
            Advertisement ad1 = Advertisement.create(
                    "Desarrollador Full Stack Java",
                    true,
                    "Buscamos desarrollador con experiencia en Java, Spring Boot, React. Trabajo remoto disponible.",
                    category1,
                    location1,
                    JobType.FULL_TIME,
                    recruiter1,
                    company1
            );
            advertisementRepository.save(ad1);

            Advertisement ad2 = Advertisement.create(
                    "Especialista en Recursos Humanos",
                    true,
                    "Vacante para especialista en RRHH con experiencia en reclutamiento y selección de personal.",
                    category2,
                    location2,
                    JobType.FULL_TIME,
                    recruiter2,
                    company2
            );
            advertisementRepository.save(ad2);

            Advertisement ad3 = Advertisement.create(
                    "Marketing Digital - Medio Tiempo",
                    true,
                    "Oportunidad para profesional en marketing digital, manejo de redes sociales y campañas online.",
                    category3,
                    location1,
                    JobType.PART_TIME,
                    recruiter1,
                    company3
            );
            advertisementRepository.save(ad3);

            Advertisement ad4 = Advertisement.create(
                    "Desarrollador Frontend React - Remoto",
                    true,
                    "Desarrollador Frontend con experiencia en React, TypeScript. Trabajo 100% remoto.",
                    category1,
                    location3,
                    JobType.REMOTE,
                    recruiter2,
                    company1
            );
            advertisementRepository.save(ad4);

            // 6. Crear AcademicInfo
            AcademicInfo academic1 = AcademicInfo.create(
                    applicant1,
                    "Universidad Nacional de Ingeniería",
                    "Ingeniería de Sistemas",
                    "Ingeniería de Software",
                    LocalDate.of(2013, 3, 1),
                    LocalDate.of(2018, 12, 15),
                    true,
                    "GPA: 4.2/5.0",
                    "4.2/5.0"
            );
            academicInfoRepository.save(academic1);

            AcademicInfo academic2 = AcademicInfo.create(
                    applicant2,
                    "Universidad del Pacífico",
                    "Administración de Empresas",
                    "Administración",
                    LocalDate.of(2016, 3, 1),
                    LocalDate.of(2020, 12, 20),
                    true,
                    "GPA: 4.5/5.0",
                    "4.5/5.0"
            );
            academicInfoRepository.save(academic2);

            AcademicInfo academic3 = AcademicInfo.create(
                    applicant1,
                    "Universidad Nacional de Ingeniería",
                    "Maestría en Ciencias de la Computación",
                    "Inteligencia Artificial",
                    LocalDate.of(2019, 3, 1),
                    LocalDate.of(2021, 12, 15),
                    true,
                    "Especialización en Inteligencia Artificial",
                    "Excelente"
            );
            academicInfoRepository.save(academic3);

            // 7. Crear WorkExperience
            WorkExperience workExp1 = WorkExperience.create(
                    applicant1,
                    "TechCorp Solutions",
                    "Desarrollador Java Junior",
                    LocalDate.of(2019, 1, 15),
                    LocalDate.of(2021, 6, 30),
                    false,
                    "Desarrollo de aplicaciones web con Java y Spring Framework",
                    "Lima, Perú"
            );
            workExperienceRepository.save(workExp1);

            WorkExperience workExp2 = WorkExperience.create(
                    applicant1,
                    "StartupTech",
                    "Desarrollador Full Stack",
                    LocalDate.of(2021, 7, 1),
                    null,
                    true,
                    "Desarrollo de aplicaciones full stack con React y Node.js",
                    "Lima, Perú"
            );
            workExperienceRepository.save(workExp2);

            WorkExperience workExp3 = WorkExperience.create(
                    applicant2,
                    "Marketing Agency",
                    "Asistente de Marketing",
                    LocalDate.of(2020, 3, 1),
                    LocalDate.of(2022, 12, 31),
                    false,
                    "Gestión de redes sociales y campañas publicitarias",
                    "Arequipa, Perú"
            );
            workExperienceRepository.save(workExp3);

            WorkExperience workExp4 = WorkExperience.create(
                    applicant2,
                    "Digital Solutions",
                    "Especialista en Marketing Digital",
                    LocalDate.of(2023, 1, 1),
                    null,
                    true,
                    "Estrategias de marketing digital y SEO",
                    "Lima, Perú"
            );
            workExperienceRepository.save(workExp4);

            return ApiResponse.ok("Datos de seed creados exitosamente. Se crearon: " +
                    "3 Locations, 4 JobCategories, 3 Companies, 6 AppUsers, 4 Advertisements, " +
                    "3 AcademicInfo, 4 WorkExperiences");

        } catch (Exception e) {
            return ApiResponse.badRequest("Error al crear datos de seed: " + e.getMessage());
        }
    }
}

