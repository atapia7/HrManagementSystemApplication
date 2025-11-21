package com.upc.hrsystem.application.Interview;

import com.upc.hrsystem.application.Interview.Command.DeleteInterviewCommand;
import com.upc.hrsystem.domain.entity.Interview;
import com.upc.hrsystem.domain.repository.InterviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteInterviewCommandHandler {
    private final InterviewRepository repository;

    public void handle(DeleteInterviewCommand cmd) {
        Interview interview = repository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("Interview not found"));

        repository.deleteById(cmd.getId());
    }
}

