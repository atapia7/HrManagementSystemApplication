package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.Interview;
import com.upc.hrsystem.domain.enums.InterviewStatus;

import java.util.List;
import java.util.Optional;

public interface InterviewRepository {
    Interview save(Interview interview);
    Optional<Interview> findById(Long id);
    Optional<Interview> findByIdWithRelations(Long id);
    List<Interview> findAll();
    List<Interview> findAllWithRelations();
    void deleteById(Long id);
    List<Interview> findByApplicationId(Long applicationId);
    List<Interview> findByApplicationIdWithRelations(Long applicationId);
    List<Interview> findByInterviewerId(Long interviewerId);
    List<Interview> findByInterviewerIdWithRelations(Long interviewerId);
    List<Interview> findByStatus(InterviewStatus status);
    List<Interview> findByStatusWithRelations(InterviewStatus status);
}
