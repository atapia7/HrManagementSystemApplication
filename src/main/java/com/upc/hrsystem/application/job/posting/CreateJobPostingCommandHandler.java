package com.upc.hrsystem.application.job.posting;

import com.upc.hrsystem.application.job.posting.Command.CreateJobPostingCommand;
import com.upc.hrsystem.domain.entity.*;
import com.upc.hrsystem.domain.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateJobPostingCommandHandler {
    private final JobPostingRepository repository;
    private final JobCategoryRepository categoryRepository;
    private final LocationRepository locationRepository;
    private final AppUserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final HiringTeamRepository hiringTeamRepository;

    public Long handle(CreateJobPostingCommand cmd) {
        // Validar que el company existe
        Company company = companyRepository.findById(cmd.getCompanyId())
                .orElseThrow(() -> new IllegalArgumentException("Company not found with id: " + cmd.getCompanyId()));

        // Validar que el location existe
        Location location = locationRepository.findById(cmd.getLocationId())
                .orElseThrow(() -> new IllegalArgumentException("Location not found with id: " + cmd.getLocationId()));

        // Buscar entidades opcionales
        JobCategory category = null;
        if (cmd.getCategoryId() != null) {
            category = categoryRepository.findById(cmd.getCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Category not found with id: " + cmd.getCategoryId()));
        }

        AppUser recruiter = null;
        if (cmd.getRecruiterId() != null) {
            recruiter = userRepository.findById(cmd.getRecruiterId())
                    .orElseThrow(() -> new IllegalArgumentException("Recruiter not found with id: " + cmd.getRecruiterId()));
        }

        HiringTeam hiringTeam = null;
        if (cmd.getHiringTeamId() != null) {
            hiringTeam = hiringTeamRepository.findById(cmd.getHiringTeamId())
                    .orElseThrow(() -> new IllegalArgumentException("Hiring team not found with id: " + cmd.getHiringTeamId()));
        }

        JobPosting jobPosting = JobPosting.create(
                cmd.getTitle(),
                cmd.getDescription(),
                cmd.getRequirements(),
                cmd.getResponsibilities(),
                cmd.getBenefits(),
                category,
                location,
                cmd.getEmploymentType(),
                cmd.getExperienceLevel(),
                cmd.getMinimumEducation(),
                cmd.getSalaryMin(),
                cmd.getSalaryMax(),
                cmd.getSalaryPeriod(),
                cmd.getVacancies(),
                cmd.getApplicationDeadline(),
                recruiter,
                company,
                hiringTeam
        );

        repository.save(jobPosting);

        return jobPosting.getId();
    }
}
