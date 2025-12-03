package com.upc.hrsystem.application.application.status.history;

import com.upc.hrsystem.application.application.status.history.Command.CreateApplicationStatusHistoryCommand;
import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.entity.ApplicationStatusHistory;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.RecruitmentStage;
import com.upc.hrsystem.domain.repository.ApplicationRepository;
import com.upc.hrsystem.domain.repository.ApplicationStatusHistoryRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.RecruitmentStageRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateApplicationStatusHistoryCommandHandler {

    private final ApplicationStatusHistoryRepository statusHistoryRepository;
    private final ApplicationRepository applicationRepository;
    private final AppUserRepository appUserRepository;
    private final RecruitmentStageRepository recruitmentStageRepository;

    @Transactional
    public ApplicationStatusHistory handle(CreateApplicationStatusHistoryCommand command) {
        // Validar que exista la aplicación
        Application application = applicationRepository.findById(command.getApplicationId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Application with id " + command.getApplicationId() + " not found"));

        // Obtener usuario que realiza el cambio (si no es automático)
        AppUser changedBy = null;
        if (!command.isAutomated() && command.getChangedByUserId() != null) {
            changedBy = appUserRepository.findById(command.getChangedByUserId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "User with id " + command.getChangedByUserId() + " not found"));
        }

        // Obtener etapa de reclutamiento (si se proporciona)
        RecruitmentStage recruitmentStage = null;
        if (command.getRecruitmentStageId() != null) {
            recruitmentStage = recruitmentStageRepository.findById(command.getRecruitmentStageId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "RecruitmentStage with id " + command.getRecruitmentStageId() + " not found"));
        }

        // Crear el historial usando el método factory apropiado
        ApplicationStatusHistory statusHistory;
        if (command.isAutomated()) {
            statusHistory = ApplicationStatusHistory.createAutomated(
                    application,
                    command.getFromStatus(),
                    command.getToStatus(),
                    command.getReason()
            );
        } else {
            statusHistory = ApplicationStatusHistory.createManual(
                    application,
                    command.getFromStatus(),
                    command.getToStatus(),
                    command.getReason(),
                    command.getComments(),
                    changedBy,
                    recruitmentStage
            );
        }

        return statusHistoryRepository.save(statusHistory);
    }
}
