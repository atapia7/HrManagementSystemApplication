package com.upc.hrsystem.application.ApplicationEvaluation;

import com.upc.hrsystem.application.ApplicationEvaluation.Command.UpdateApplicationEvaluationCommand;
import com.upc.hrsystem.domain.entity.ApplicationEvaluation;
import com.upc.hrsystem.domain.repository.ApplicationEvaluationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateApplicationEvaluationCommandHandler {
    private final ApplicationEvaluationRepository repository;

    public void handle(UpdateApplicationEvaluationCommand cmd) {
        ApplicationEvaluation evaluation = repository.findById(cmd.getApplicationEvaluationId())
                .orElseThrow(() -> new IllegalArgumentException("ApplicationEvaluation not found"));

        evaluation.update(
                cmd.getRating(),
                cmd.getComments(),
                cmd.getEvaluationDate(),
                cmd.getEvaluationType()
        );

        repository.save(evaluation);
    }
}

