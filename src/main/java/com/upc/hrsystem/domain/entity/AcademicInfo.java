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

    @Column(nullable = false)
    private LocalDateTime CreateAt;

    @Column(nullable = true)
    private LocalDateTime UpdateAt;

//    @Column(nullable = false)
//    private Long appUserId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_user_id", nullable = false)
    private AppUser appUser;

    @Column(nullable = false, length = 200)
    private String institutionName;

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
}