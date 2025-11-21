package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.ApplicationEvaluation;
import com.upc.hrsystem.domain.enums.EvaluationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaApplicationEvaluationRepository extends JpaRepository<ApplicationEvaluation, Long> {

    @Query("SELECT DISTINCT ae FROM ApplicationEvaluation ae " +
            "LEFT JOIN FETCH ae.application " +
            "LEFT JOIN FETCH ae.evaluator " +
            "WHERE ae.application.id = :applicationId")
    List<ApplicationEvaluation> findByApplicationIdWithRelations(@Param("applicationId") Long applicationId);

    @Query("SELECT ae FROM ApplicationEvaluation ae WHERE ae.application.id = :applicationId")
    List<ApplicationEvaluation> findByApplicationId(@Param("applicationId") Long applicationId);

    @Query("SELECT ae FROM ApplicationEvaluation ae WHERE ae.evaluator.id = :evaluatorId")
    List<ApplicationEvaluation> findByEvaluatorId(@Param("evaluatorId") Long evaluatorId);

    List<ApplicationEvaluation> findByEvaluationType(EvaluationType evaluationType);
}
