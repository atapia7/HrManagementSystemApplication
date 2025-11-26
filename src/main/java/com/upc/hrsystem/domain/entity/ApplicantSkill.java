package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Representa una habilidad de un candidato con su nivel de competencia.
 * Relación Many-to-Many entre AppUser y Skill con atributos adicionales.
 */
@Entity
@Table(name = "applicant_skills", 
    uniqueConstraints = @UniqueConstraint(columnNames = {"applicant_id", "skill_id"}),
    indexes = {
        @Index(name = "idx_applicant_skill_applicant", columnList = "applicant_id"),
        @Index(name = "idx_applicant_skill_skill", columnList = "skill_id"),
        @Index(name = "idx_applicant_skill_proficiency", columnList = "proficiency_level")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicantSkill {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "applicant_id", nullable = false)
    private AppUser applicant;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "proficiency_level", nullable = false, length = 50)
    private ProficiencyLevel proficiencyLevel;
    
    /**
     * Años de experiencia con esta habilidad específica
     */
    @Column(nullable = false)
    private Integer yearsOfExperience;
    
    /**
     * Indica si la habilidad ha sido verificada (certificación, prueba, etc.)
     */
    @Column(nullable = false)
    private boolean isVerified;
    
    /**
     * Método de verificación (si aplica)
     */
    @Column(length = 200)
    private String verificationMethod;
    
    /**
     * Fecha de verificación
     */
    private LocalDateTime verifiedAt;
    
    /**
     * Notas adicionales sobre la habilidad
     */
    @Column(columnDefinition = "TEXT")
    private String notes;
    
    /**
     * Indica si el candidato destacó esta habilidad como principal
     */
    @Column(nullable = false)
    private boolean isFeatured;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    private ApplicantSkill(AppUser applicant, Skill skill, ProficiencyLevel proficiencyLevel, 
                           Integer yearsOfExperience, boolean isVerified, String verificationMethod,
                           String notes, boolean isFeatured) {
        this.applicant = applicant;
        this.skill = skill;
        this.proficiencyLevel = proficiencyLevel;
        this.yearsOfExperience = yearsOfExperience;
        this.isVerified = isVerified;
        this.verificationMethod = verificationMethod;
        this.notes = notes;
        this.isFeatured = isFeatured;
        this.verifiedAt = isVerified ? LocalDateTime.now() : null;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
    }
    
    public static ApplicantSkill create(AppUser applicant, Skill skill, ProficiencyLevel proficiencyLevel,
                                       Integer yearsOfExperience, boolean isVerified, 
                                       String verificationMethod, String notes, boolean isFeatured) {
        if (applicant == null) {
            throw new IllegalArgumentException("Applicant is required");
        }
        if (skill == null) {
            throw new IllegalArgumentException("Skill is required");
        }
        if (proficiencyLevel == null) {
            throw new IllegalArgumentException("Proficiency level is required");
        }
        if (yearsOfExperience == null || yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience must be >= 0");
        }
        if (isVerified && (verificationMethod == null || verificationMethod.trim().isEmpty())) {
            throw new IllegalArgumentException("Verification method is required when skill is verified");
        }
        
        return new ApplicantSkill(applicant, skill, proficiencyLevel, yearsOfExperience, 
                                 isVerified, verificationMethod, notes, isFeatured);
    }
    
    public void updateProficiency(ProficiencyLevel proficiencyLevel, Integer yearsOfExperience) {
        if (proficiencyLevel != null) {
            this.proficiencyLevel = proficiencyLevel;
        }
        if (yearsOfExperience != null && yearsOfExperience >= 0) {
            this.yearsOfExperience = yearsOfExperience;
        }
        this.updatedAt = LocalDateTime.now();
    }
    
    public void verify(String verificationMethod) {
        if (verificationMethod == null || verificationMethod.trim().isEmpty()) {
            throw new IllegalArgumentException("Verification method is required");
        }
        this.isVerified = true;
        this.verificationMethod = verificationMethod;
        this.verifiedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public void unverify() {
        this.isVerified = false;
        this.verificationMethod = null;
        this.verifiedAt = null;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void feature() {
        this.isFeatured = true;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void unfeature() {
        this.isFeatured = false;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void updateNotes(String notes) {
        this.notes = notes;
        this.updatedAt = LocalDateTime.now();
    }
}
