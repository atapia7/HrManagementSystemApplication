package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.ApplicationEvaluation;
import com.upc.hrsystem.domain.enums.EvaluationType;

import java.util.List;
import java.util.Optional;

public interface ApplicationEvaluationRepository {
    ApplicationEvaluation save(ApplicationEvaluation applicationEvaluation);
    Optional<ApplicationEvaluation> findById(Long id);
    List<ApplicationEvaluation> findAll();
    void deleteById(Long id);
    List<ApplicationEvaluation> findByApplicationId(Long applicationId);
    List<ApplicationEvaluation> findByEvaluatorId(Long evaluatorId);
    List<ApplicationEvaluation> findByEvaluationType(EvaluationType evaluationType);
}
