package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.Interview;

import java.util.List;
import java.util.Optional;

public interface InterviewRepository {
    Interview save(Interview interview);
    Optional<Interview> findById(Long id);
    List<Interview> findAll();
    void deleteById(Long id);
    List<Interview> findByAdvertisementAppUserId(Long advertisementAppUserId);
    List<Interview> findByInterviewerId(Long interviewerId);
    List<Interview> findByIsCompleted(Boolean isCompleted);
    List<Interview> findByInterviewType(com.upc.hrsystem.domain.enums.InterviewType interviewType);
}

