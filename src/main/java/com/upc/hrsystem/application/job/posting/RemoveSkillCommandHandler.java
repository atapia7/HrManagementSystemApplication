package com.upc.hrsystem.application.job.posting;

import com.upc.hrsystem.application.job.posting.Command.RemoveSkillCommand;
import com.upc.hrsystem.domain.entity.JobPosting;
import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.repository.JobPostingRepository;
import com.upc.hrsystem.domain.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class RemoveSkillCommandHandler {
    private final JobPostingRepository repository;
    private final SkillRepository skillRepository;

    public void handle(RemoveSkillCommand cmd) {
        JobPosting jobPosting = repository.findById(cmd.getJobPostingId())
                .orElseThrow(() -> new IllegalArgumentException("Job posting not found with id: " + cmd.getJobPostingId()));

        Skill skill = skillRepository.findById(cmd.getSkillId())
                .orElseThrow(() -> new IllegalArgumentException("Skill not found with id: " + cmd.getSkillId()));

        jobPosting.removeRequiredSkill(skill);

        repository.save(jobPosting);
    }
}
