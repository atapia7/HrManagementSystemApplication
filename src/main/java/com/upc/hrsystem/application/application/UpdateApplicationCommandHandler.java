package com.upc.hrsystem.application.application;

import com.upc.hrsystem.application.application.Command.UpdateApplicationCommand;
import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.RecruitmentStage;
import com.upc.hrsystem.domain.repository.ApplicationRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.RecruitmentStageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateApplicationCommandHandler {
    private final ApplicationRepository repository;
    private final AppUserRepository userRepository;
    private final RecruitmentStageRepository stageRepository;

    public void handle(UpdateApplicationCommand cmd) {
        Application application = repository.findById(cmd.getApplicationId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found with id: " + cmd.getApplicationId()));

        // Actualizar status si se proporciona
        if (cmd.getStatus() != null) {
            AppUser reviewedBy = null;
            if (cmd.getReviewedById() != null) {
                reviewedBy = userRepository.findById(cmd.getReviewedById())
                        .orElseThrow(() -> new IllegalArgumentException("Reviewer not found with id: " + cmd.getReviewedById()));
            }
            application.updateStatus(cmd.getStatus(), reviewedBy, cmd.getNotes());
        }

        // Actualizar matching score
        if (cmd.getMatchingScore() != null) {
            application.setMatchingScore(cmd.getMatchingScore());
        }

        // Actualizar stage actual
        if (cmd.getCurrentStageId() != null) {
            RecruitmentStage stage = stageRepository.findById(cmd.getCurrentStageId())
                    .orElseThrow(() -> new IllegalArgumentException("Stage not found with id: " + cmd.getCurrentStageId()));
            application.setCurrentStage(stage);
        }

        // Actualizar notes si se proporcionan y no se actualizó status
        if (cmd.getNotes() != null && cmd.getStatus() == null) {
            application.setNotes(cmd.getNotes());
        }

        application.setUpdatedAt(java.time.LocalDateTime.now());
        repository.save(application);
    }
}
