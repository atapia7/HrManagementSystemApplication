package com.upc.hrsystem.domain.entity;
import com.upc.hrsystem.domain.enums.AdvertisementAppUserStatus;
import com.upc.hrsystem.domain.enums.MilitaryStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "advertisement_app_users",
        uniqueConstraints = @UniqueConstraint(columnNames = {"advertisement_id", "app_user_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdvertisementAppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private LocalDateTime CreateAt;

    @Column(nullable = true)
    private LocalDateTime UpdateAt;

    @Column(nullable = false)
    private Long advertisementId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisement_id", nullable = false)
    private Advertisement advertisement;

    @Column(nullable = false)
    private Long appUserId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_user_id", nullable = false)
    private AppUser appUser;

    // Cambiado a Enum
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private AdvertisementAppUserStatus status;

    // Cambiado a Enum
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private MilitaryStatus militaryStatus;

    @Column
    private LocalDateTime endDate;

    @Column(nullable = false)
    private Integer workExperience;

    @Column(nullable = false, length = 400)
    private String cvPath;
}