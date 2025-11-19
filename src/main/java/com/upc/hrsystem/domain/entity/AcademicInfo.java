package com.upc.hrsystem.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "academic_infos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AcademicInfo  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

//    @Column(nullable = false)
//    private Long appUserId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_user_id", nullable = false)
    private AppUser appUser;

    @Column(nullable = false, length = 200)
    private String institutionName;

    public static AcademicInfo create(
            AppUser appUser,
            String institutionName,
            String degree,
            String fieldOfStudy,
            LocalDate startDate,
            LocalDate endDate,
            Boolean isCompleted,
            String description,
            String grade) {

        return AcademicInfo.builder()
                .appUser(appUser)
                .institutionName(institutionName)
                .degree(degree)
                .fieldOfStudy(fieldOfStudy)
                .startDate(startDate)
                .endDate(endDate)
                .isCompleted(isCompleted)
                .description(description)
                .grade(grade)
                .createAt(LocalDateTime.now())
                .build();
    }

    public void update(
            AppUser appUser, // Aunque el usuario no debe cambiar, es buena práctica pasarlo
            String institutionName,
            String degree,
            String fieldOfStudy,
            LocalDate startDate,
            LocalDate endDate,
            Boolean isCompleted,
            String description,
            String grade) {

        if (!this.appUser.equals(appUser)) {
            throw new IllegalArgumentException("No se puede cambiar el propietario del registro académico.");
        }

        this.institutionName = institutionName;
        this.degree = degree;
        this.fieldOfStudy = fieldOfStudy;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isCompleted = isCompleted;
        this.description = description;
        this.grade = grade;
        this.updateAt = LocalDateTime.now(); // Establece la fecha de actualización
    }

    @Column(nullable = false, length = 200)
    private String degree; // Título obtenido

    @Column(length = 100)
    private String fieldOfStudy; // Campo de estudio

    @Column
    private LocalDate startDate;

    @Column
    private LocalDate endDate;

    @Column
    private Boolean isCompleted;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 50)
    private String grade; // Calificación o GPA

    @Column(nullable = false)
    private LocalDateTime createAt;

    @Column(nullable = true)
    private LocalDateTime updateAt;

}