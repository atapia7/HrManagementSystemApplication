package com.upc.hrsystem.domain.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "app_user_roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppUserRole  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;


    @Column(nullable = false)
    private Long appUserRoleId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_user_id", nullable = false)
    private AppUser app_user_id;

    @Column(nullable = false)
    private Long appRoleId;

    @Column(nullable = false)
    private LocalDateTime CreateAt;

    @Column(nullable = true)
    private LocalDateTime UpdateAt;
/*
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_role_id", nullable = false)
    private AppRole appRole;*/

    private AppUserRole(Long appUserRoleId, AppUser appUser, Long appRoleId) {
        this.appUserRoleId = appUserRoleId;
        this.app_user_id = appUser;
        this.appRoleId = appRoleId;
        this.CreateAt = LocalDateTime.now();
        this.UpdateAt = null;
    }

    public static AppUserRole create(Long appUserRoleId, AppUser appUser, Long appRoleId) {
        if (appUserRoleId == null) {
            throw new IllegalArgumentException("AppUserRoleId is required");
        }
        if (appUser == null) {
            throw new IllegalArgumentException("AppUser is required");
        }
        if (appRoleId == null) {
            throw new IllegalArgumentException("AppRoleId is required");
        }
        return new AppUserRole(appUserRoleId, appUser, appRoleId);
    }

    public void update(Long appUserRoleId, Long appRoleId) {
        if (appUserRoleId != null) {
            this.appUserRoleId = appUserRoleId;
        }
        if (appRoleId != null) {
            this.appRoleId = appRoleId;
        }
        this.UpdateAt = LocalDateTime.now();
    }
}
