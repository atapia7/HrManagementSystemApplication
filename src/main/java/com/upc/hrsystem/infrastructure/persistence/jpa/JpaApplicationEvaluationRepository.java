package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.ApplicationEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaApplicationEvaluationRepository extends JpaRepository<ApplicationEvaluation, Long> {
    List<ApplicationEvaluation> findByAdvertisementAppUserId(Long advertisementAppUserId);
    List<ApplicationEvaluation> findByEvaluatorId(Long evaluatorId);
    List<ApplicationEvaluation> findByEvaluationType(com.upc.hrsystem.domain.enums.EvaluationType evaluationType);
}

