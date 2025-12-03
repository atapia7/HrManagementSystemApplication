package com.upc.hrsystem.application.job.posting;

import com.upc.hrsystem.application.job.posting.Command.UpdateJobPostingCommand;
import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.domain.entity.JobPosting;
import com.upc.hrsystem.domain.entity.Location;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import com.upc.hrsystem.domain.repository.JobPostingRepository;
import com.upc.hrsystem.domain.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateJobPostingCommandHandler {
    private final JobPostingRepository repository;
    private final JobCategoryRepository categoryRepository;
    private final LocationRepository locationRepository;

    public void handle(UpdateJobPostingCommand cmd) {
        JobPosting jobPosting = repository.findById(cmd.getJobPostingId())
                .orElseThrow(() -> new IllegalArgumentException("Job posting not found with id: " + cmd.getJobPostingId()));

        JobCategory category = null;
        if (cmd.getCategoryId() != null) {
            category = categoryRepository.findById(cmd.getCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Category not found with id: " + cmd.getCategoryId()));
        }

        Location location = null;
        if (cmd.getLocationId() != null) {
            location = locationRepository.findById(cmd.getLocationId())
                    .orElseThrow(() -> new IllegalArgumentException("Location not found with id: " + cmd.getLocationId()));
        }

        jobPosting.update(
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
                cmd.getApplicationDeadline()
        );

        repository.save(jobPosting);
    }
}
