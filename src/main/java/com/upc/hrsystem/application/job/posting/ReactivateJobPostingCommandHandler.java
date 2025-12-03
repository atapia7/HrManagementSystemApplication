package com.upc.hrsystem.application.job.posting;

import com.upc.hrsystem.application.job.posting.Command.ReactivateJobPostingCommand;
import com.upc.hrsystem.domain.entity.JobPosting;
import com.upc.hrsystem.domain.repository.JobPostingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ReactivateJobPostingCommandHandler {
    private final JobPostingRepository repository;

    public void handle(ReactivateJobPostingCommand cmd) {
        JobPosting jobPosting = repository.findById(cmd.getJobPostingId())
                .orElseThrow(() -> new IllegalArgumentException("Job posting not found with id: " + cmd.getJobPostingId()));

        jobPosting.reactivate();

        repository.save(jobPosting);
    }
}
