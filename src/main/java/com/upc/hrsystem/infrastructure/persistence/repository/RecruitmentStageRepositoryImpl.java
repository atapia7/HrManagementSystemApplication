package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.RecruitmentStage;
import com.upc.hrsystem.domain.repository.RecruitmentStageRepository;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaRecruitmentStageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RecruitmentStageRepositoryImpl implements RecruitmentStageRepository {

    private final JpaRecruitmentStageRepository jpaRepository;

    @Override
    public RecruitmentStage save(RecruitmentStage stage) {
        return jpaRepository.save(stage);
    }

    @Override
    public Optional<RecruitmentStage> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<RecruitmentStage> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public List<RecruitmentStage> findByJobPostingId(Long jobPostingId) {
        return jpaRepository.findByJobPostingId(jobPostingId);
    }

    @Override
    public List<RecruitmentStage> findByJobPostingIdOrderByOrderIndexAsc(Long jobPostingId) {
        return jpaRepository.findByJobPostingIdOrderByOrderIndexAsc(jobPostingId);
    }

    @Override
    public List<RecruitmentStage> findByIsRequired(boolean isRequired) {
        return jpaRepository.findByIsRequired(isRequired);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
