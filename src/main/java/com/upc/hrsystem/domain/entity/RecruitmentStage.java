package com.upc.hrsystem.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Representa una etapa en el proceso de reclutamiento.
 * Cada oferta de trabajo puede tener sus propias etapas personalizadas.
 */
@Entity
@Table(name = "recruitment_stages", indexes = {
   @Index(name = "idx_recruitment_stage_job", columnList = "job_posting_id"),
    @Index(name = "idx_recruitment_stage_order", columnList = "order_index")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecruitmentStage {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Nombre de la etapa (ej: "CV Screening"," Phone Interview", "Technical Test")
     */
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    /**
     * Orden de la etapa en el proceso (1, 2, 3, etc.)
     */
    @Column(name = "order_index", nullable = false)
    private Integer orderIndex;
    
    /**
     * Duración estimada en días para completar esta etapa
     */
    private Integer estimatedDurationDays;
    
    /**
     * Indica si esta etapa es obligatoria
     */
    @Column(nullable = false)
    private boolean isRequired;
    
    /**
     * Indica si la etapa está activa
     */
    @Column(nullable = false)
    private boolean isActive;
    
    /**
     * Oferta de trabajo a la que pertenece esta etapa
     * NOTA: Cuando renombremos Advertisement a JobPosting, actualizar esta referencia
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_posting_id", nullable = false)
    private Advertisement jobPosting;
    
    /**
     * Etapa anterior en el flujo (opcional)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "previous_stage_id")
    private RecruitmentStage previousStage;
    
    /**
     * Etapa siguiente en el flujo (opcional)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "next_stage_id")
    private RecruitmentStage nextStage;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_user_id")
    private AppUser createdBy;
    
    private RecruitmentStage(String name, String description, Integer orderIndex,
                             Integer estimatedDurationDays, boolean isRequired,
                             Advertisement jobPosting, AppUser createdBy) {
        this.name = name;
        this.description = description;
        this.orderIndex = orderIndex;
        this.estimatedDurationDays = estimatedDurationDays;
        this.isRequired = isRequired;
        this.isActive = true;
        this.jobPosting = jobPosting;
        this.createdBy = createdBy;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
    }
    
    public static RecruitmentStage create(String name, String description, Integer orderIndex,
                                          Integer estimatedDurationDays, boolean isRequired,
                                          Advertisement jobPosting, AppUser createdBy) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Stage name is required");
        }
        if (orderIndex == null || orderIndex < 1) {
            throw new IllegalArgumentException("Order index must be >= 1");
        }
        if (jobPosting == null) {
            throw new IllegalArgumentException("Job posting is required");
        }
        
        return new RecruitmentStage(name.trim(), description, orderIndex,
                                   estimatedDurationDays, isRequired, jobPosting, createdBy);
    }
    
    public void update(String name, String description, Integer orderIndex,
                      Integer estimatedDurationDays, boolean isRequired) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
        if (description != null) {
            this.description = description;
        }
        if (orderIndex != null && orderIndex >= 1) {
            this.orderIndex = orderIndex;
        }
        if (estimatedDurationDays != null) {
            this.estimatedDurationDays = estimatedDurationDays;
        }
        this.isRequired = isRequired;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void activate() {
        this.isActive = true;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void deactivate() {
        this.isActive = false;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void setPreviousStage(RecruitmentStage previousStage) {
        this.previousStage = previousStage;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void setNextStage(RecruitmentStage nextStage) {
        this.nextStage = nextStage;
        this.updatedAt = LocalDateTime.now();
    }
}
