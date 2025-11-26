package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.entity.*;
import com.upc.hrsystem.domain.enums.Gender;
import com.upc.hrsystem.domain.enums.Role;
import com.upc.hrsystem.domain.utility.Email;
import com.upc.hrsystem.domain.utility.Password;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "app_users", indexes = {
    @Index(name = "idx_user_email", columnList = "email"),
    @Index(name = "idx_user_username", columnList = "username"),
    @Index(name = "idx_user_status", columnList = "enabled")
})
@Getter
@Setter
@AllArgsConstructor
@Builder
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String firstName;

    @Column(nullable = false, length = 50)
    private String  lastName;

    @Column(nullable = false, length = 300, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, length = 20)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Gender gender;

    @Column(nullable = false, length = 100, unique = true)
    private String email;

    @Column
    private LocalDate birthDate;

    @Column(length = 500)
    private String address;

    @Column(length = 20)
    private String identificationNumber;

    @Column(columnDefinition = "TEXT")
    private String bio;

    @Column(nullable = false)
    private boolean enabled;

    @Column(nullable = false)
    private boolean emailVerified;

    @Column(nullable = false)
    private boolean profileCompleted;

    private LocalDateTime emailVerifiedAt;

    @Column
    private String profilePicturePath;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    @Builder.Default
    private Set<Role> roles = new HashSet<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;

    @OneToMany(mappedBy = "appUser", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Application> applications = new ArrayList<>();

    @OneToMany(mappedBy = "appUser", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<AcademicInfo> academicInfos = new ArrayList<>();

    @OneToMany(mappedBy = "appUser", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<WorkExperience> workExperiences = new ArrayList<>();

    @OneToMany(mappedBy = "recruiter", cascade = CascadeType.ALL)
    @Builder.Default
    private List<JobPosting> assignedJobPostings = new ArrayList<>();

    @OneToMany(mappedBy = "applicant", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ApplicantSkill> skills = new ArrayList<>();

    public AppUser() {
        // requerido por JPA y MapStruct
    }

    private AppUser(String firstName, String lastName, Gender gender, LocalDate birthDate,
                    String identificationNumber, String username, String password,
                    String email, String phoneNumber, String address, Set<Role> roles) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthDate = birthDate;
        this.identificationNumber = identificationNumber;
        this.username = Email.validate(username);
        this.password = Password.encode(password);
        this.email = Email.validate(email);
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.enabled = true;
        this.emailVerified = false;
        this.profileCompleted = false;
        this.roles = roles != null ? roles : new HashSet<>();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
        this.applications = new ArrayList<>();
        this.academicInfos = new ArrayList<>();
        this.workExperiences = new ArrayList<>();
        this.assignedJobPostings = new ArrayList<>();
        this.skills = new ArrayList<>();
    }

    public static AppUser create(String firstName, String lastName, Gender gender,
                                 LocalDate birthDate, String identificationNumber,
                                 String username, String password, String email,
                                 String phoneNumber, String address, Set<Role> roles) {
        if (roles == null || roles.isEmpty()) {
            throw new IllegalArgumentException("At least one role is required");
        }
        return new AppUser(firstName, lastName, gender, birthDate, identificationNumber,
                username, password, email, phoneNumber, address, roles);
    }

    public static AppUser createApplicant(String firstName, String lastName, Gender gender,
                                          LocalDate birthDate, String identificationNumber,
                                          String username, String password, String email,
                                          String phoneNumber, String address) {
        Set<Role> roles = new HashSet<>();
        roles.add(Role.APPLICANT);
        return create(firstName, lastName, gender, birthDate, identificationNumber,
                username, password, email, phoneNumber, address, roles);
    }

    public static AppUser createRecruiter(String firstName, String lastName, Gender gender,
                                          LocalDate birthDate, String identificationNumber,
                                          String username, String password, String email,
                                          String phoneNumber, String address) {
        Set<Role> roles = new HashSet<>();
        roles.add(Role.RECRUITER);
        return create(firstName, lastName, gender, birthDate, identificationNumber,
                username, password, email, phoneNumber, address, roles);
    }

    public void updatePersonalInfo(String firstName, String lastName, Gender gender,
                                   LocalDate birthDate, String identificationNumber) {
        validateActive();
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthDate = birthDate;
        this.identificationNumber = identificationNumber;
        markAsUpdated();
    }

    public void updateContactInfo(String email, String phoneNumber, String address) {
        validateActive();
        this.email = Email.validate(email);
        this.phoneNumber = phoneNumber;
        this.address = address;
        markAsUpdated();
    }

    public void updateProfileInfo(String bio, String profilePicturePath) {
        validateActive();
        this.bio = bio;
        markAsUpdated();
    }

    public void deactivate() {
        this.enabled = false;
        markAsUpdated();
    }

    public void activate() {
        this.enabled = true;
        markAsUpdated();
    }

    public void verifyEmail() {
        this.emailVerified = true;
        this.emailVerifiedAt = LocalDateTime.now();
        checkProfileCompletion();
        markAsUpdated();
    }

    public void recordLogin() {
        this.lastLoginAt = LocalDateTime.now();
        markAsUpdated();
    }

    public void addRole(Role role) {
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }
        this.roles.add(role);
        markAsUpdated();
    }

    public void removeRole(Role role) {
        if (this.roles.size() <= 1) {
            throw new IllegalStateException("User must have at least one role");
        }
        this.roles.remove(role);
        markAsUpdated();
    }

    public boolean hasRole(Role role) {
        return this.roles.contains(role);
    }

    public boolean hasAnyRole(Role... roles) {
        for (Role role : roles) {
            if (this.roles.contains(role)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasAllRoles(Role... roles) {
        for (Role role : roles) {
            if (!this.roles.contains(role)) {
                return false;
            }
        }
        return true;
    }

    public boolean isRecruiter() {
        return hasRole(Role.RECRUITER) || hasRole(Role.ADMIN) || hasRole(Role.HIRING_MANAGER);
    }

    public boolean isApplicant() {
        return hasRole(Role.APPLICANT);
    }

    public boolean isAdmin() {
        return hasRole(Role.ADMIN);
    }

    private void validateActive() {
        if (!this.enabled) {
            throw new IllegalStateException("User account is disabled");
        }
    }

    private void markAsUpdated() {
        this.updatedAt = LocalDateTime.now();
    }

    private void checkProfileCompletion() {
        boolean isComplete = this.emailVerified &&
                this.firstName != null && !this.firstName.trim().isEmpty() &&
                this.lastName != null && !this.lastName.trim().isEmpty() &&
                this.phoneNumber != null && !this.phoneNumber.trim().isEmpty();
        
        if (this.profileCompleted != isComplete) {
            this.profileCompleted = isComplete;
        }
    }

    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }
}