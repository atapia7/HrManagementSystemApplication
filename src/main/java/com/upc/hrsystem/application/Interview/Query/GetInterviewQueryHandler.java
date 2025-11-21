package com.upc.hrsystem.application.Interview.Query;

import com.upc.hrsystem.domain.entity.Interview;
import com.upc.hrsystem.domain.repository.InterviewRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class GetInterviewQueryHandler {
    private final InterviewRepository repository;

    public Optional<Interview> findById(Long id) {
        return repository.findById(id);
    }

    public List<Interview> findAll() {
        return repository.findAll();
    }

    public List<Interview> findByAdvertisementAppUserId(Long advertisementAppUserId) {
        return repository.findByAdvertisementAppUserId(advertisementAppUserId);
    }

    public List<Interview> findByInterviewerId(Long interviewerId) {
        return repository.findByInterviewerId(interviewerId);
    }

    public List<Interview> findByIsCompleted(Boolean isCompleted) {
        return repository.findByIsCompleted(isCompleted);
    }

    public List<Interview> findByInterviewType(com.upc.hrsystem.domain.enums.InterviewType interviewType) {
        return repository.findByInterviewType(interviewType);
    }
}

