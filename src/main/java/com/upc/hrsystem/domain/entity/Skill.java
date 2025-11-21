package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.SkillCategory;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Representa una habilidad o competencia en el sistema.
 * Catálogo centralizado de skills que pueden ser asociados a candidatos y ofertas.
 */
@Entity
@Table(name = "skills", indexes = {
    @Index(name = "idx_skill_name", columnList = "name"),
    @Index(name = "idx_skill_category", columnList = "category")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Skill {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 100)
    private String name;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private SkillCategory category;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    /**
     * Indica si el skill está activo y disponible para uso
     */
    @Column(nullable = false)
    private boolean isActive;
    
    /**
     * Categoría de trabajo relacionada (opcional)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_category_id")
    private JobCategory relatedJobCategory;
    
    /**
     * Contador de cuántos candidatos tienen este skill
     */
    @Column(nullable = false)
    private Integer candidateCount;
    
    /**
     * Contador de cuántas ofertas requieren este skill
     */
    @Column(nullable = false)
    private Integer jobPostingCount;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    private Skill(String name, SkillCategory category, String description, JobCategory relatedJobCategory) {
        this.name = name;
        this.category = category;
        this.description = description;
        this.relatedJobCategory = relatedJobCategory;
        this.isActive = true;
        this.candidateCount = 0;
        this.jobPostingCount = 0;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
    }
    
    public static Skill create(String name, SkillCategory category, String description, JobCategory relatedJobCategory) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Skill name is required");
        }
        if (category == null) {
            throw new IllegalArgumentException("Skill category is required");
        }
        
        return new Skill(name.trim(), category, description, relatedJobCategory);
    }
    
    public void update(String name, SkillCategory category, String description, JobCategory relatedJobCategory) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
        if (category != null) {
            this.category = category;
        }
        if (description != null) {
            this.description = description;
        }
        this.relatedJobCategory = relatedJobCategory;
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
    
    public void incrementCandidateCount() {
        this.candidateCount++;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void decrementCandidateCount() {
        if (this.candidateCount > 0) {
            this.candidateCount--;
            this.updatedAt = LocalDateTime.now();
        }
    }
    
    public void incrementJobPostingCount() {
        this.jobPostingCount++;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void decrementJobPostingCount() {
        if (this.jobPostingCount > 0) {
            this.jobPostingCount--;
            this.updatedAt = LocalDateTime.now();
        }
    }
}
