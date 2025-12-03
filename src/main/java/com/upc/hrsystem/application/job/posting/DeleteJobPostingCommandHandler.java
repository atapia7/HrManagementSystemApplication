package com.upc.hrsystem.application.job.posting;

import com.upc.hrsystem.application.job.posting.Command.DeleteJobPostingCommand;
import com.upc.hrsystem.domain.repository.JobPostingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteJobPostingCommandHandler {
    private final JobPostingRepository repository;

    public void handle(DeleteJobPostingCommand cmd) {
        if (!repository.findById(cmd.getJobPostingId()).isPresent()) {
            throw new IllegalArgumentException("Job posting not found with id: " + cmd.getJobPostingId());
        }

        repository.deleteById(cmd.getJobPostingId());
    }
}
