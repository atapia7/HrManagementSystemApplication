package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Interview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaInterviewRepository extends JpaRepository<Interview, Long> {
    List<Interview> findByAdvertisementAppUserId(Long advertisementAppUserId);
    List<Interview> findByInterviewerId(Long interviewerId);
    List<Interview> findByIsCompleted(Boolean isCompleted);
    List<Interview> findByInterviewType(com.upc.hrsystem.domain.enums.InterviewType interviewType);
}

