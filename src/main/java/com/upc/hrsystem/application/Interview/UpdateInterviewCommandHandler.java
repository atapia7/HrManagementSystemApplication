package com.upc.hrsystem.application.Interview;

import com.upc.hrsystem.application.Interview.Command.UpdateInterviewCommand;
import com.upc.hrsystem.domain.entity.Interview;
import com.upc.hrsystem.domain.repository.InterviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateInterviewCommandHandler {
    private final InterviewRepository repository;

    public void handle(UpdateInterviewCommand cmd) {
        Interview interview = repository.findById(cmd.getInterviewId())
                .orElseThrow(() -> new IllegalArgumentException("Interview not found"));

        interview.update(
                cmd.getScheduledDate(),
                cmd.getLocation(),
                cmd.getInterviewType(),
                cmd.getNotes(),
                cmd.getIsCompleted(),
                cmd.getCompletedDate(),
                cmd.getFeedback(),
                cmd.getNotificationSent()
        );

        repository.save(interview);
    }
}

