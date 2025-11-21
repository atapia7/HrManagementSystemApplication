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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisement_id", nullable = false)
    private Advertisement advertisement;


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

    private AdvertisementAppUser(Advertisement advertisement, AppUser appUser, AdvertisementAppUserStatus status, MilitaryStatus militaryStatus, LocalDateTime endDate, Integer workExperience, String cvPath) {
        this.advertisement = advertisement;
        this.appUser = appUser;
        this.status = status;
        this.militaryStatus = militaryStatus;
        this.endDate = endDate;
        this.workExperience = workExperience;
        this.cvPath = cvPath;
        this.CreateAt = LocalDateTime.now();
        this.UpdateAt = null;
    }

    public static AdvertisementAppUser create(Advertisement advertisement, AppUser appUser, AdvertisementAppUserStatus status, MilitaryStatus militaryStatus, LocalDateTime endDate, Integer workExperience, String cvPath) {
        if (advertisement == null) {
            throw new IllegalArgumentException("Advertisement is required");
        }
        if (appUser == null) {
            throw new IllegalArgumentException("AppUser is required");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status is required");
        }
        if (militaryStatus == null) {
            throw new IllegalArgumentException("MilitaryStatus is required");
        }
        if (workExperience == null || workExperience < 0) {
            throw new IllegalArgumentException("WorkExperience must be a non-negative integer");
        }
        if (cvPath == null || cvPath.trim().isEmpty()) {
            throw new IllegalArgumentException("CV path is required");
        }
        return new AdvertisementAppUser(advertisement, appUser, status, militaryStatus, endDate, workExperience, cvPath);
    }

    public void update(AdvertisementAppUserStatus status, MilitaryStatus militaryStatus, LocalDateTime endDate, Integer workExperience, String cvPath) {
        if (status != null) {
            this.status = status;
        }
        if (militaryStatus != null) {
            this.militaryStatus = militaryStatus;
        }
        if (endDate != null) {
            this.endDate = endDate;
        }
        if (workExperience != null) {
            if (workExperience < 0) {
                throw new IllegalArgumentException("WorkExperience must be a non-negative integer");
            }
            this.workExperience = workExperience;
        }
        if (cvPath != null && !cvPath.trim().isEmpty()) {
            this.cvPath = cvPath;
        }
        this.UpdateAt = LocalDateTime.now();
    }
}