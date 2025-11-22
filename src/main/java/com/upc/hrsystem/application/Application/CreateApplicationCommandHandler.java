package com.upc.hrsystem.application.Application;

import com.upc.hrsystem.application.Application.Command.CreateApplicationCommand;
import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.JobPosting;
import com.upc.hrsystem.domain.repository.ApplicationRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.JobPostingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateApplicationCommandHandler {
    private final ApplicationRepository repository;
    private final AppUserRepository userRepository;
    private final JobPostingRepository jobPostingRepository;

    public Long handle(CreateApplicationCommand cmd) {
        // Buscar el usuario
        AppUser user = userRepository.findById(cmd.getAppUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + cmd.getAppUserId()));

        // Buscar el job posting
        JobPosting jobPosting = jobPostingRepository.findById(cmd.getJobPostingId())
                .orElseThrow(() -> new IllegalArgumentException("Job posting not found with id: " + cmd.getJobPostingId()));

        Application application = Application.create(
                jobPosting,
                user,
                cmd.getSource(),
                cmd.getCoverLetter(),
                cmd.getCvPath(),
                cmd.getYearsOfExperience()
        );

        repository.save(application);

        return application.getId();
    }
}
