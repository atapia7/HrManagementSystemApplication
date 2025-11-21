package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.ApplicationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Historial de cambios de estado de una aplicación.
 * Proporciona auditoría completa del proceso de una solicitud.
 */
@Entity
@Table(name = "application_status_history", indexes = {
    @Index(name = "idx_app_status_hist_application", columnList = "application_id"),
    @Index(name = "idx_app_status_hist_changed_at", columnList = "changed_at")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationStatusHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Aplicación a la que pertenece este historial
     * NOTA: Cuando renombremos Application a Application, actualizar esta referencia
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false)
    private Application application;
    
    /**
     * Estado anterior
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private ApplicationStatus fromStatus;
    
    /**
     * Nuevo estado
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private ApplicationStatus toStatus;
    
    /**
     * Razón o motivo del cambio de estado
     */
    @Column(columnDefinition = "TEXT")
    private String reason;
    
    /**
     * Comentarios adicionales sobre el cambio
     */
    @Column(columnDefinition = "TEXT")
    private String comments;
    
    /**
     * Usuario que realizó el cambio
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "changed_by_user_id")
    private AppUser changedBy;
    
    /**
     * Fecha y hora del cambio
     */
    @Column(name = "changed_at", nullable = false)
    private LocalDateTime changedAt;
    
    /**
     * Etapa del proceso en la que se hizo el cambio (opcional)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recruitment_stage_id")
    private RecruitmentStage recruitmentStage;
    
    /**
     * Indica si fue un cambio automático (por sistema) o manual
     */
    @Column(nullable = false)
    private boolean isAutomated;
    
    private ApplicationStatusHistory(Application application, ApplicationStatus fromStatus, ApplicationStatus toStatus,
                                    String reason, String comments, AppUser changedBy,
                                    RecruitmentStage recruitmentStage, boolean isAutomated) {
        this.application = application;
        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
        this.reason = reason;
        this.comments = comments;
        this.changedBy = changedBy;
        this.recruitmentStage = recruitmentStage;
        this.isAutomated = isAutomated;
        this.changedAt = LocalDateTime.now();
    }
    
    public static ApplicationStatusHistory create(Application application, ApplicationStatus fromStatus,
                                                  ApplicationStatus toStatus, String reason,
                                                  String comments, AppUser changedBy,
                                                  RecruitmentStage recruitmentStage, boolean isAutomated) {
        if (application == null) {
            throw new IllegalArgumentException("Application is required");
        }
        if (toStatus == null) {
            throw new IllegalArgumentException("New status (toStatus) is required");
        }
        if (!isAutomated && changedBy == null) {
            throw new IllegalArgumentException("ChangedBy user is required for manual changes");
        }
        
        return new ApplicationStatusHistory(application, fromStatus, toStatus, reason,
                                           comments, changedBy, recruitmentStage, isAutomated);
    }
    
    /**
     * Crea un registro automático de cambio de estado
     */
    public static ApplicationStatusHistory createAutomated(Application application,
                                                           ApplicationStatus fromStatus,
                                                           ApplicationStatus toStatus,
                                                           String reason) {
        return create(application, fromStatus, toStatus, reason, null, null, null, true);
    }
    
    /**
     * Crea un registro manual de cambio de estado
     */
    public static ApplicationStatusHistory createManual(Application application,
                                                        ApplicationStatus fromStatus,
                                                        ApplicationStatus toStatus,
                                                        String reason, String comments,
                                                        AppUser changedBy,
                                                        RecruitmentStage recruitmentStage) {
        return create(application, fromStatus, toStatus, reason, comments, changedBy, recruitmentStage, false);
    }
    
    public boolean isStatusProgression() {
        if (fromStatus == null) {
            return true; // Primer estado
        }
        // Lógica simple: verificar si el nuevo estado es "mejor" que el anterior
        return toStatus.ordinal() > fromStatus.ordinal() &&
               toStatus != ApplicationStatus.REJECTED &&
               toStatus != ApplicationStatus.WITHDRAWN;
    }
    
    public boolean isStatusRegression() {
        if (fromStatus == null) {
            return false;
        }
        return toStatus.ordinal() < fromStatus.ordinal();
    }
}
