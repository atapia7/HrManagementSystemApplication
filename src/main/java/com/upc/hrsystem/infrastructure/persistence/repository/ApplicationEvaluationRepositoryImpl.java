package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.ApplicationEvaluation;
import com.upc.hrsystem.domain.repository.ApplicationEvaluationRepository;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaApplicationEvaluationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ApplicationEvaluationRepositoryImpl implements ApplicationEvaluationRepository {

    private final JpaApplicationEvaluationRepository jpaRepository;

    @Override
    public ApplicationEvaluation save(ApplicationEvaluation applicationEvaluation) {
        return jpaRepository.save(applicationEvaluation);
    }

    @Override
    public Optional<ApplicationEvaluation> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<ApplicationEvaluation> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<ApplicationEvaluation> findByAdvertisementAppUserId(Long advertisementAppUserId) {
        return jpaRepository.findByAdvertisementAppUserId(advertisementAppUserId);
    }

    @Override
    public List<ApplicationEvaluation> findByEvaluatorId(Long evaluatorId) {
        return jpaRepository.findByEvaluatorId(evaluatorId);
    }

    @Override
    public List<ApplicationEvaluation> findByEvaluationType(com.upc.hrsystem.domain.enums.EvaluationType evaluationType) {
        return jpaRepository.findByEvaluationType(evaluationType);
    }
}

