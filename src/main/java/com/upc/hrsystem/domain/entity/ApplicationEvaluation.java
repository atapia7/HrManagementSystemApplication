package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.EvaluationType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "application_evaluations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationEvaluation  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private LocalDateTime CreateAt;

    @Column(nullable = true)
    private LocalDateTime UpdateAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisementAppUserId", nullable = false)
    private AdvertisementAppUser advertisementAppUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluatorId", nullable = false)
    private AppUser evaluator;

    @Column
    private Integer rating; // Calificación numérica (ej: 1-10)

    @Column(columnDefinition = "TEXT")
    private String comments;

    @Column(nullable = false)
    private LocalDateTime evaluationDate;

    // Cambiado a Enum
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private EvaluationType evaluationType;
}