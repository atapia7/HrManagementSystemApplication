package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.JobType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "advertisements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Advertisement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private LocalDateTime CreateAt;

    @Column(nullable = true)
    private LocalDateTime UpdateAt;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false)
    private Boolean status;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    // Cambiado a Enum
    @ManyToOne(fetch = FetchType.LAZY)
    private JobCategory categoryid;

    // Location se mantiene como entidad porque puede tener múltiples campos
    @Column(nullable = false)
    private Integer locationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    // Cambiado a Enum
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private JobType jobType;

    @Column
    private Long recruiterId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recruiter_id")
    private AppUser recruiter;

    @OneToMany(mappedBy = "advertisement", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<AdvertisementAppUser> advertisementAppUsers = new ArrayList<>();
}