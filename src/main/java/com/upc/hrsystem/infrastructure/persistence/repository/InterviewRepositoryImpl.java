package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.Interview;
import com.upc.hrsystem.domain.enums.InterviewStatus;
import com.upc.hrsystem.domain.repository.InterviewRepository;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaInterviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class InterviewRepositoryImpl implements InterviewRepository {

    private final JpaInterviewRepository jpaRepository;

    @Override
    public Interview save(Interview interview) {
        return jpaRepository.save(interview);
    }

    @Override
    public Optional<Interview> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<Interview> findByIdWithRelations(Long id) {
        return jpaRepository.findByIdWithRelations(id);
    }

    @Override
    public List<Interview> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public List<Interview> findAllWithRelations() {
        return jpaRepository.findAllWithRelations();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<Interview> findByApplicationId(Long applicationId) {
        return jpaRepository.findByApplicationId(applicationId);
    }

    @Override
    public List<Interview> findByApplicationIdWithRelations(Long applicationId) {
        return jpaRepository.findByApplicationIdWithRelations(applicationId);
    }

    @Override
    public List<Interview> findByInterviewerId(Long interviewerId) {
        return jpaRepository.findByInterviewerId(interviewerId);
    }

    @Override
    public List<Interview> findByInterviewerIdWithRelations(Long interviewerId) {
        return jpaRepository.findByInterviewerIdWithRelations(interviewerId);
    }

    @Override
    public List<Interview> findByStatus(InterviewStatus status) {
        return jpaRepository.findByStatus(status);
    }

    @Override
    public List<Interview> findByStatusWithRelations(InterviewStatus status) {
        return jpaRepository.findByStatusWithRelations(status);
    }
}
