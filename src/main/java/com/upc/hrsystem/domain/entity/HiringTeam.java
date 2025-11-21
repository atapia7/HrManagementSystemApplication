package com.upc.hrsystem.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Representa un equipo de contratación/reclutamiento.
 * Permite gestionar ofertas de trabajo por equipos en lugar de usuarios individuales.
 */
@Entity
@Table(name = "hiring_teams", indexes = {
    @Index(name = "idx_hiring_team_company", columnList = "company_id"),
    @Index(name = "idx_hiring_team_active", columnList = "is_active")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HiringTeam {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 150)
    private String name;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    /**
     * Empresa a la que pertenece este equipo
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    
    /**
     * Líder del equipo de contratación
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_lead_id")
    private AppUser teamLead;
    
    /**
     * Miembros del equipo de contratación
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "hiring_team_members",
        joinColumns = @JoinColumn(name = "team_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    @Builder.Default
    private Set<AppUser> members = new HashSet<>();
    
    /**
     * Indica si el equipo está activo
     */
    @Column(name = "is_active", nullable = false)
    private boolean isActive;
    
    /**
     * Número máximo de miembros permitidos en el equipo
     */
    private Integer maxMembers;
    
    /**
     * Email de contacto del equipo
     */
    @Column(length = 100)
    private String contactEmail;
    
    /**
     * Número de ofertas de trabajo asignadas actualmente
     */
    @Column(nullable = false)
    private Integer activeJobPostingsCount;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_user_id")
    private AppUser createdBy;
    
    private HiringTeam(String name, String description, Company company, AppUser teamLead,
                       Integer maxMembers, String contactEmail, AppUser createdBy) {
        this.name = name;
        this.description = description;
        this.company = company;
        this.teamLead = teamLead;
        this.members = new HashSet<>();
        if (teamLead != null) {
            this.members.add(teamLead); // El líder es automáticamente miembro
        }
        this.isActive = true;
        this.maxMembers = maxMembers;
        this.contactEmail = contactEmail;
        this.activeJobPostingsCount = 0;
        this.createdBy = createdBy;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
    }
    
    public static HiringTeam create(String name, String description, Company company,
                                   AppUser teamLead, Integer maxMembers, String contactEmail,
                                   AppUser createdBy) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name is required");
        }
        if (company == null) {
            throw new IllegalArgumentException("Company is required");
        }
        
        return new HiringTeam(name.trim(), description, company, teamLead,
                            maxMembers, contactEmail, createdBy);
    }
    
    public void update(String name, String description, Integer maxMembers, String contactEmail) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
        if (description != null) {
            this.description = description;
        }
        if (maxMembers != null && maxMembers > 0) {
            if (this.members.size() > maxMembers) {
                throw new IllegalArgumentException("Cannot set max members below current member count");
            }
            this.maxMembers = maxMembers;
        }
        if (contactEmail != null) {
            this.contactEmail = contactEmail;
        }
        this.updatedAt = LocalDateTime.now();
    }
    
    public void setTeamLead(AppUser newTeamLead) {
        if (newTeamLead == null) {
            throw new IllegalArgumentException("Team lead cannot be null");
        }
        this.teamLead = newTeamLead;
        // Asegurar que el líder sea miembro
        if (!this.members.contains(newTeamLead)) {
            addMember(newTeamLead);
        }
        this.updatedAt = LocalDateTime.now();
    }
    
    public void addMember(AppUser user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        if (this.maxMembers != null && this.members.size() >= this.maxMembers) {
            throw new IllegalStateException("Team has reached maximum member capacity");
        }
        if (this.members.contains(user)) {
            throw new IllegalStateException("User is already a member of this team");
        }
        
        this.members.add(user);
        this.updatedAt = LocalDateTime.now();
    }
    
    public void removeMember(AppUser user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        if (user.equals(this.teamLead)) {
            throw new IllegalStateException("Cannot remove team lead. Assign a new lead first.");
        }
        if (!this.members.contains(user)) {
            throw new IllegalStateException("User is not a member of this team");
        }
        
        this.members.remove(user);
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
    
    public void incrementActiveJobPostings() {
        this.activeJobPostingsCount++;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void decrementActiveJobPostings() {
        if (this.activeJobPostingsCount > 0) {
            this.activeJobPostingsCount--;
            this.updatedAt = LocalDateTime.now();
        }
    }
    
    public boolean isMember(AppUser user) {
        return this.members.contains(user);
    }
    
    public boolean isFull() {
        return this.maxMembers != null && this.members.size() >= this.maxMembers;
    }
    
    public int getMemberCount() {
        return this.members.size();
    }
}
