package com.upc.hrsystem.application.ApplicationEvaluation;

import com.upc.hrsystem.application.ApplicationEvaluation.Command.DeleteApplicationEvaluationCommand;
import com.upc.hrsystem.domain.entity.ApplicationEvaluation;
import com.upc.hrsystem.domain.repository.ApplicationEvaluationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteApplicationEvaluationCommandHandler {
    private final ApplicationEvaluationRepository repository;

    public void handle(DeleteApplicationEvaluationCommand cmd) {
        ApplicationEvaluation evaluation = repository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("ApplicationEvaluation not found"));

        repository.deleteById(cmd.getId());
    }
}

