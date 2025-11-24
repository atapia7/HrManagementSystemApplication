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
import java.time.LocalDateTime;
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
    private final ApplicationRepository applicationRepository;
    private final HiringTeamRepository hiringTeamRepository;
    private final JobPostingRepository jobPostingRepository;
    private final ApplicationDocumentRepository applicationDocumentRepository;
    private final JobOfferRepository jobOfferRepository;
    private final SkillRepository skillRepository;
    private final WorkExperienceRepository workExperienceRepository;
    private final ApplicantSkillRepository applicantSkillRepository;
    private final ApplicationStatusHistoryRepository applicationStatusHistoryRepository;
    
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
                    "Av. Arequipa 1234, Miraflores",
                    IndustryType.INFORMATION_TECHNOLOGY,
                    150,
                    25,
                    "/logos/tech_solutions.png"
            );
            
            Company company2 = Company.create(
                    "Financial Corp",
                    "Servicios financieros innovadores",
                    "www.financialcorp.com",
                    "987654322",
                    "info@financialcorp.com",
                    "Jr. Cusco 567, Centro",
                    IndustryType.FINANCE,
                    80,
                    10,
                    "/logos/financial_corp.png"
            );
            
            Company company3 = Company.create(
                    "Health Plus",
                    "Soluciones de salud digital",
                    "www.healthplus.com",
                    "987654323",
                    "contact@healthplus.com",
                    "Av. La Cultura 890, Cusco",
                    IndustryType.HEALTHCARE,
                    120,
                    15,
                    "/logos/health_plus.png"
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
                    "juan.perez@email.com",
                    "password123",
                    "juan.perez@email.com",
                    "987654001",
                    "Av. Principal 123, Lima",
                    Set.of(Role.ADMIN, Role.APPLICANT)
            );

            AppUser user2 = AppUser.create(
                    "María",
                    "García",
                    Gender.FEMALE,
                    LocalDate.of(1992, 8, 20),
                    "87654321",
                    "maria.garcia@email.com",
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
                    "carlos.lopez@email.com",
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
                    "ana.martinez@email.com",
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

            // 7. Crear JobPostings
            JobPosting jobPosting1 = JobPosting.create(
                    "Desarrollador Full Stack Senior",
                    "Buscamos desarrollador con experiencia en Java y React para trabajar en proyectos innovadores",
                    "- 5+ años de experiencia en desarrollo web\n- Java, Spring Boot\n- React, TypeScript\n- Bases de datos SQL",
                    "- Diseñar y desarrollar nuevas funcionalidades\n- Mantener código existente\n- Code reviews",
                    "- Seguro de salud\n- Bonos por desempeño\n- Trabajo remoto flexible",
                    category1,
                    location1,
                    EmploymentType.FULL_TIME,
                    ExperienceLevel.SENIOR,
                   EducationLevel.BACHELOR,
                    new BigDecimal("4000"),
                    new BigDecimal("6000"),
                    SalaryPeriod.ANNUALLY,
                    2,
                    LocalDate.now().plusMonths(2),
                    user3,
                    company1,
                    team1
            );

            JobPosting jobPosting2 = JobPosting.create(
                    "Data Scientist",
                    "Analista de datos con conocimientos en Python y Machine Learning",
                    "- 3+ años en análisis de datos\n- Python, Pandas, Scikit-learn\n- SQL avanzado",
                    "- Análisis de datos complejos\n- Desarrollo de modelos predictivos\n- Visualización de datos",
                    "- Plan de carrera\n- Capacitaciones\n- Ambiente colaborativo",
                    category2,
                    location2,
                    EmploymentType.FULL_TIME,
                    ExperienceLevel.MID_LEVEL,
                    EducationLevel.MASTER,
                    new BigDecimal("3500"),
                    new BigDecimal("5000"),
                    SalaryPeriod.ANNUALLY,
                    1,
                    LocalDate.now().plusMonths(1),
                    user3,
                    company2,
                    team2
            );

            JobPosting jobPosting3 = JobPosting.create(
                    "DevOps Engineer",
                    "Especialista en automatización y despliegue continuo",
                    "- Docker, Kubernetes\n- CI/CD (Jenkins, GitLab)\n- AWS o Azure",
                    "- Gestionar infraestructura cloud\n- Automatizar despliegues\n- Monitoreo de sistemas",
                    "- Horario flexible\n- Equipos de última generación",
                    category3,
                    location1,
                    EmploymentType.FREELANCE,
                    ExperienceLevel.MID_LEVEL,
                    EducationLevel.BACHELOR,
                    new BigDecimal("3000"),
                    new BigDecimal("4500"),
                    SalaryPeriod.ANNUALLY,
                    1,
                    LocalDate.now().plusMonths(2),
                    user3,
                    company1,
                    team1
            );

            jobPostingRepository.save(jobPosting1);
            jobPostingRepository.save(jobPosting2);
            jobPostingRepository.save(jobPosting3);

            // Publicar algunos job postings
            jobPosting1.publish();
            jobPosting2.publish();
            jobPostingRepository.save(jobPosting1);
            jobPostingRepository.save(jobPosting2);

            // 8. Crear Applications
            Application application1 = Application.create(
                    jobPosting1,
                    user1,
                    ApplicationSource.COMPANY_WEBSITE,
                    "Estimados señores, adjunto mi CV para la posición de Desarrollador Full Stack. Tengo amplia experiencia con las tecnologías requeridas.",
                    "/cv/juan_perez_cv.pdf",
                    5
            );
            application1.setMatchingScore(85);

            Application application2 = Application.create(
                    jobPosting2,
                    user2,
                    ApplicationSource.SOCIAL_MEDIA,
                    "Me interesa mucho la posición de Data Scientist. Cuento con maestría y experiencia en ML.",
                    "/cv/maria_garcia_cv.pdf",
                    3
            );
            application2.setMatchingScore(92);

            Application application3 = Application.create(
                    jobPosting1,
                    user4,
                    ApplicationSource.REFERRAL,
                    "Referido por Juan Pérez. Me gustaría formar parte del equipo de desarrollo.",
                    "/cv/ana_martinez_cv.pdf",
                    2
            );
            application3.setMatchingScore(78);

            applicationRepository.save(application1);
            applicationRepository.save(application2);
            applicationRepository.save(application3);

            // 9. Crear ApplicationDocuments
            ApplicationDocument doc1 = ApplicationDocument.create(
                    application1,
                    DocumentType.CV,
                    "juan_perez_cv.pdf",
                    "/documents/cv/juan_perez_cv.pdf",
                    "https://storage.example.com/cv/juan_perez_cv.pdf",
                    245876L,
                    "application/pdf",
                    true,
                    "a1b2c3d4e5f6",
                    user1
            );

            ApplicationDocument doc2 = ApplicationDocument.create(
                    application1,
                    DocumentType.CV,
                    "certificado_java.pdf",
                    "/documents/certs/cert_java.pdf",
                    "https://storage.example.com/certs/cert_java.pdf",
                    125340L,
                    "application/pdf",
                    false,
                    "x1y2z3a4b5c6",
                    user1
            );

            ApplicationDocument doc3 = ApplicationDocument.create(
                    application2,
                    DocumentType.CV,
                    "maria_garcia_cv.pdf",
                    "/documents/cv/maria_garcia_cv.pdf",
                    "https://storage.example.com/cv/maria_garcia_cv.pdf",
                    198432L,
                    "application/pdf",
                    true,
                    "m1n2o3p4q5r6",
                    user2
            );

            ApplicationDocument doc4 = ApplicationDocument.create(
                    application3,
                    DocumentType.CV,
                    "ana_martinez_cv.pdf",
                    "/documents/cv/ana_martinez_cv.pdf",
                    null,
                    156234L,
                    "application/pdf",
                    true,
                    "s1t2u3v4w5x6",
                    user4
            );

            applicationDocumentRepository.save(doc1);
            applicationDocumentRepository.save(doc2);
            applicationDocumentRepository.save(doc3);
            applicationDocumentRepository.save(doc4);

            // Marcar algunos documentos como revisados
            doc1.markAsReviewed();
            doc3.markAsReviewed();
            applicationDocumentRepository.save(doc1);
            applicationDocumentRepository.save(doc3);

            // 10. Crear JobOffers
            JobOffer offer1 = JobOffer.create(
                    application1,
                    new BigDecimal("5500"),
                    "USD",
                    SalaryPeriod.ANNUALLY,
                    new BigDecimal("1000"),
                    "- Seguro de salud premium\n- 30 días de vacaciones\n- Bonos anuales",
                    LocalDate.now().plusMonths(1),
                    "Lima, Perú - Híbrido",
                    true,
                    60,
                    "Contrato indefinido con período de prueba de 3 meses",
                    null,
                    90,
                    30,
                    LocalDateTime.now().plusDays(15),
                    "Candidato excelente, aprobar rápidamente",
                    user3
            );

            JobOffer offer2 = JobOffer.create(
                    application2,
                    new BigDecimal("4500"),
                    "USD",
                    SalaryPeriod.ANNUALLY,
                    new BigDecimal("800"),
                    "- Seguro de salud\n- Capacitaciones\n- Bonos por desempeño",
                    LocalDate.now().plusMonths(1),
                    "Arequipa, Perú",
                    false,
                    0,
                    "Contrato a plazo fijo renovable",
                    12,
                    60,
                    25,
                    LocalDateTime.now().plusDays(10),
                    "Perfil muy adecuado para el puesto",
                    user3
            );

            jobOfferRepository.save(offer1);
            jobOfferRepository.save(offer2);

            // Enviar una oferta
            offer1.send();
            jobOfferRepository.save(offer1);

            // 11. Crear Skills
            Skill skill1 = Skill.create("Java", "Lenguaje de programación orientado a objetos", SkillCategory.SOFT_SKILL, category1);
            Skill skill2 = Skill.create("Spring Boot", "Framework para desarrollo de aplicaciones Java", SkillCategory.DOMAIN_KNOWLEDGE, category1);
            Skill skill3 = Skill.create("Python", "Lenguaje de programación versátil", SkillCategory.TECHNICAL, category2);
            Skill skill4 = Skill.create("React", "Biblioteca de JavaScript para interfaces de usuario", SkillCategory.LANGUAGE, category1);
            Skill skill5 = Skill.create("SQL", "Lenguaje de consulta estructurado para bases de datos", SkillCategory.CERTIFICATION, category1);
            
            skillRepository.save(skill1);
            skillRepository.save(skill2);
            skillRepository.save(skill3);
            skillRepository.save(skill4);
            skillRepository.save(skill5);

            // 12. Crear WorkExperience (experiencias laborales)
            WorkExperience exp1 = WorkExperience.create(
                    user1,
                    "Tech Innovators S.A.",
                    "Senior Software Engineer",
                    EmploymentType.FULL_TIME,
                    IndustryType.INFORMATION_TECHNOLOGY,
                    LocalDate.of(2020, 3, 1),
                    LocalDate.of(2023, 12, 31),
                    false,
                    "Desarrollo de aplicaciones empresariales con Spring Boot y React",
                    "achievements.com",
                    "- Lideré equipo de 5 desarrolladores\n- Implementé microservicios con Spring Cloud\n- Reduje tiempo de deployment en 40%"
            );
            
            WorkExperience exp2 = WorkExperience.create(
                    user1,
                    "Digital Solutions Corp",
                    "Full Stack Developer",
                    EmploymentType.FULL_TIME,
                    IndustryType.INFORMATION_TECHNOLOGY,
                    LocalDate.of(2024, 1, 15),
                    LocalDate.of(2024, 12, 21),
                    false,
                    "Desarrollo web full stack con tecnologías modernas",
                    "true",
                    "- Desarrollo de APIs RESTful\n- Implementación de CI/CD pipelines\n- Code reviews y mentoring"
            );
            
            WorkExperience exp3 = WorkExperience.create(
                    user2,
                    "Analytics Hub",
                    "Data Analyst",
                    EmploymentType.FULL_TIME,
                    IndustryType.FINANCE,
                    LocalDate.of(2021, 6, 1),
                    LocalDate.of(2024, 2, 28),
                    false,
                    "Análisis de datos y visualización con Python y Power BI",
                    "achievements.com",
                    "- Creación de dashboards interactivos\n- Análisis predictivo con ML\n- Automatización de reportes"
            );
            
            workExperienceRepository.save(exp1);
            workExperienceRepository.save(exp2);
            workExperienceRepository.save(exp3);
            
            // Agregar skills a las experiencias laborales
            exp1.addSkill(skill1);
            exp1.addSkill(skill2);
            exp1.addSkill(skill4);
            exp2.addSkill(skill1);
            exp2.addSkill(skill5);
            exp3.addSkill(skill3);
            exp3.addSkill(skill5);
            
            workExperienceRepository.save(exp1);
            workExperienceRepository.save(exp2);
            workExperienceRepository.save(exp3);

            // 13. Crear ApplicantSkills (habilidades de candidatos con nivel)
            ApplicantSkill appSkill1 = ApplicantSkill.create(
                    user1,
                    skill1,
                    ProficiencyLevel.EXPERT,
                    5,
                    true,
                    "Oracle Certified Professional Java SE 11 Developer",
                    "5+ años de experiencia en desarrollo empresarial con Java",
                    true
            );
            
            ApplicantSkill appSkill2 = ApplicantSkill.create(
                    user1,
                    skill2,
                    ProficiencyLevel.ADVANCED,
                    4,
                    true,
                    "Spring Professional Certification",
                    "Experiencia en microservicios y arquitectura cloud-native",
                    true
            );
            
            ApplicantSkill appSkill3 = ApplicantSkill.create(
                    user1,
                    skill4,
                    ProficiencyLevel.ADVANCED,
                    3,
                    false,
                    null,
                    "Desarrollo de SPAs y componentes reutilizables",
                    false
            );
            
            ApplicantSkill appSkill4 = ApplicantSkill.create(
                    user2,
                    skill3,
                    ProficiencyLevel.EXPERT,
                    4,
                    true,
                    "Python Institute PCAP Certification",
                    "Especializado en análisis de datos y machine learning",
                    true
            );
            
            ApplicantSkill appSkill5 = ApplicantSkill.create(
                    user2,
                    skill5,
                    ProficiencyLevel.ADVANCED,
                    4,
                    false,
                    null,
                    "Experiencia con PostgreSQL, MySQL y optimización de queries",
                    false
            );
            
            applicantSkillRepository.save(appSkill1);
            applicantSkillRepository.save(appSkill2);
            applicantSkillRepository.save(appSkill3);
            applicantSkillRepository.save(appSkill4);
            applicantSkillRepository.save(appSkill5);

            // 14. Crear ApplicationStatusHistory (historial de cambios de estado)
            ApplicationStatusHistory history1 = ApplicationStatusHistory.createManual(
                    application1,
                    null,
                    ApplicationStatus.SUBMITTED,
                    "Aplicación recibida y registrada en el sistema",
                    "Candidato con perfil muy interesante para el puesto",
                    user3,
                    null
            );
            
            ApplicationStatusHistory history2 = ApplicationStatusHistory.createManual(
                    application1,
                    ApplicationStatus.SUBMITTED,
                    ApplicationStatus.ASSESSMENT,
                    "Revisión inicial de documentos completada",
                    "CV y documentos verificados. Skills match 85%",
                    user3,
                    null
            );
            
            ApplicationStatusHistory history3 = ApplicationStatusHistory.createManual(
                    application1,
                    ApplicationStatus.INTERVIEW,
                    ApplicationStatus.SHORTLISTED,
                    "Candidato preseleccionado para entrevista",
                    "Experiencia y certificaciones destacadas. Programar entrevista técnica",
                    user3,
                    null
            );
            
            ApplicationStatusHistory history4 = ApplicationStatusHistory.createManual(
                    application2,
                    null,
                    ApplicationStatus.SUBMITTED,
                    "Nueva aplicación recibida",
                    "Perfil junior con potencial de crecimiento",
                    user3,
                    null
            );
            
            ApplicationStatusHistory history5 = ApplicationStatusHistory.createAutomated(
                    application3,
                    null,
                    ApplicationStatus.SUBMITTED,
                    "Aplicación automáticamente registrada desde portal de empleos"
            );
            
            applicationStatusHistoryRepository.save(history1);
            applicationStatusHistoryRepository.save(history2);
            applicationStatusHistoryRepository.save(history3);
            applicationStatusHistoryRepository.save(history4);
            applicationStatusHistoryRepository.save(history5);

            return ApiResponse.ok("Datos de seed creados exitosamente. Se crearon: " +
                    "3 Locations, 3 JobCategories, 3 Companies, 4 AppUsers, " +
                    "3 AcademicInfo, 2 HiringTeams, 3 JobPostings (2 publicados), " +
                    "3 Applications, 4 ApplicationDocuments, 2 JobOffers (1 enviado), " +
                    "5 Skills, 3 WorkExperiences (1 actual), 5 ApplicantSkills (3 verificadas, 2 destacadas), " +
                    "5 ApplicationStatusHistory (4 manuales, 1 automático)");

        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.badRequest("Error al crear datos de seed: " + e.getMessage());
        }
    }
}
