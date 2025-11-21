package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.RecruitmentStage;

import java.util.List;
import java.util.Optional;

public interface RecruitmentStageRepository {
    RecruitmentStage save(RecruitmentStage stage);
    Optional<RecruitmentStage> findById(Long id);
    List<RecruitmentStage> findAll();
    List<RecruitmentStage> findByJobPostingId(Long jobPostingId);
    List<RecruitmentStage> findByJobPostingIdOrderByOrderIndexAsc(Long jobPostingId);
    List<RecruitmentStage> findByIsRequired(boolean isRequired);
    void deleteById(Long id);
}
