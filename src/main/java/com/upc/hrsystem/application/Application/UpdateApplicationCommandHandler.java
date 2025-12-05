package com.upc.hrsystem.application.Application;

import com.upc.hrsystem.application.Application.Command.UpdateApplicationCommand;
import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.RecruitmentStage;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.domain.repository.ApplicationRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.RecruitmentStageRepository;
import com.upc.hrsystem.infrastructure.email.AsyncEmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class UpdateApplicationCommandHandler {
    private final ApplicationRepository repository;
    private final AppUserRepository userRepository;
    private final RecruitmentStageRepository stageRepository;
    private final AsyncEmailService asyncEmailService;

    public void handle(UpdateApplicationCommand cmd) {
        Application application = repository.findById(cmd.getApplicationId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found with id: " + cmd.getApplicationId()));

        ApplicationStatus oldStatus = application.getStatus();
        ApplicationStatus newStatus = cmd.getStatus();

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

        // Actualizar stage actual solo si tiene valor válido
        if (cmd.getCurrentStageId() != null && cmd.getCurrentStageId() > 0) {
            RecruitmentStage stage = stageRepository.findById(cmd.getCurrentStageId())
                    .orElseThrow(() -> new IllegalArgumentException("Stage not found with id: " + cmd.getCurrentStageId()));
            application.setCurrentStage(stage);
        }

        // SIEMPRE actualizar notes si se proporcionan
        if (cmd.getNotes() != null) {
            application.setNotes(cmd.getNotes());
        }

        application.setUpdatedAt(java.time.LocalDateTime.now());
        repository.save(application);

        // SI CAMBIÓ EL ESTADO -> ENVÍO DE CORREO (ASÍNCRONO)
        if (oldStatus != newStatus && newStatus != null) {
            try {
                AppUser user = application.getAppUser();
                String jobTitle = application.getJobPosting().getTitle();
                asyncEmailService.sendStatusEmailAsync(user.getEmail(), user.getFirstName(), jobTitle, newStatus.name());
            } catch (Exception e) {
                log.error("Error preparando envío de email: {}", e.getMessage());
            }
        }
    }
}