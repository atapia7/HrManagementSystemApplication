package com.upc.hrsystem.domain.entity;


import com.upc.hrsystem.domain.enums.Gender;
import com.upc.hrsystem.domain.enums.Role;
import com.upc.hrsystem.domain.utlity.Email;
import com.upc.hrsystem.domain.utlity.Password;
import com.upc.hrsystem.domain.utlity.Username;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "app_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private LocalDateTime createAt;

    @Column(nullable = true)
    private LocalDateTime updateAt;

    @Column(nullable = false, length = 50)
    private String firstName;

    @Column(nullable = false, length = 50)
    private String lastName;

    @Column(nullable = false, length = 300, unique = true)
    private String username;

    @Column(nullable = false, length = 50)
    private String password;

    @Column(nullable = false, length = 20)
    private String phoneNumber;

    // Cambiado a Enum
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Gender gender;

    // Nuevos campos para HU-05
    @Column(length = 100)
    private String email;

    @Column
    private LocalDate birthDate;

    @Column(length = 500)
    private String address;

    @Column(length = 20)
    private String identificationNumber;

    @Column(columnDefinition = "TEXT")
    private String bio;

    // Status
    @Column(nullable = false)
    private boolean status;

    @Column
    private String profilePicturePath;

    @Column(nullable = false)
    private Role Role;

//    @OneToMany(mappedBy = "appUser", cascade = CascadeType.ALL, orphanRemoval = true)
//    @Builder.Default
//    private List<AppUserRole> appUserRoles = new ArrayList<>();

    @OneToMany(mappedBy = "appUser", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<AdvertisementAppUser> advertisementAppUsers = new ArrayList<>();

    @OneToMany(mappedBy = "appUser", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<AcademicInfo> academicInfos = new ArrayList<>();

    @OneToMany(mappedBy = "appUser", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<WorkExperience> workExperiences = new ArrayList<>();

    @OneToMany(mappedBy = "recruiter", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Advertisement> assignedAdvertisements = new ArrayList<>();

    private AppUser(String firstName, String lastName, Gender gender, LocalDate birthDate,
                    String identificationNumber, String username, String password,
                    String email, String phoneNumber, String address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthDate = birthDate;
        this.identificationNumber = identificationNumber;
        this.username = username;
        this.password = Password.encode(password);
        this.email = Email.validate(email);
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.status = true;
        this.createAt = LocalDateTime.now();
        this.updateAt = LocalDateTime.now();
        //this.appUserRoles = new ArrayList<>();
        this.advertisementAppUsers = new ArrayList<>();
        this.academicInfos = new ArrayList<>();
        this.workExperiences = new ArrayList<>();
        this.assignedAdvertisements = new ArrayList<>();
    }

    public static AppUser create(String firstName, String lastName, Gender gender,
                                 LocalDate birthDate, String identificationNumber,
                                 String username, String password, String email,
                                 String phoneNumber, String address) {
        return new AppUser(firstName, lastName, gender, birthDate, identificationNumber,
                username, password, email, phoneNumber, address);
    }

    // Métodos de negocio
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
        this.profilePicturePath = profilePicturePath;
        markAsUpdated();
    }

    public void changePassword(String currentPassword, String newPassword) {
        validateActive();
        if (!Password.matches(currentPassword, this.password)) {
            throw new IllegalArgumentException("Invalid current password");
        }
        this.password = Password.encode(newPassword);
        markAsUpdated();
    }

    public void changeUsername(String newUsername) {
        validateActive();
        this.username = Username.validate(newUsername);
        markAsUpdated();
    }

    public void deactivate() {
        this.status = false;
        markAsUpdated();
    }

    public void activate() {
        this.status = true;
        markAsUpdated();
    }

    // Métodos de consulta
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public boolean isProfileComplete() {
        return bio != null && !bio.trim().isEmpty() &&
                profilePicturePath != null && !profilePicturePath.trim().isEmpty();
    }

    public boolean isAdult() {
        if (birthDate == null) return false;
        return LocalDate.now().getYear() - birthDate.getYear() >= 18;
    }

    public int getAge() {
        if (birthDate == null) return 0;
        return LocalDate.now().getYear() - birthDate.getYear();
    }

    public boolean getstatus(){
        return status;
    }


    private void validateActive() {
        if (this.status != true) {
            throw new IllegalStateException("User is not active");
        }
    }

    private void markAsUpdated() {
        this.updateAt = LocalDateTime.now();
    }
}