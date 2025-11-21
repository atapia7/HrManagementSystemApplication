package com.upc.hrsystem.application.ApplicationEvaluation.Query;

import com.upc.hrsystem.domain.entity.ApplicationEvaluation;
import com.upc.hrsystem.domain.repository.ApplicationEvaluationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class GetApplicationEvaluationQueryHandler {
    private final ApplicationEvaluationRepository repository;

    public Optional<ApplicationEvaluation> findById(Long id) {
        return repository.findById(id);
    }

    public List<ApplicationEvaluation> findAll() {
        return repository.findAll();
    }

    public List<ApplicationEvaluation> findByAdvertisementAppUserId(Long advertisementAppUserId) {
        return repository.findByAdvertisementAppUserId(advertisementAppUserId);
    }

    public List<ApplicationEvaluation> findByEvaluatorId(Long evaluatorId) {
        return repository.findByEvaluatorId(evaluatorId);
    }

    public List<ApplicationEvaluation> findByEvaluationType(com.upc.hrsystem.domain.enums.EvaluationType evaluationType) {
        return repository.findByEvaluationType(evaluationType);
    }
}

