package com.upc.hrsystem.domain.entity;
/*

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_role_id", nullable = false)
    private AppRole appRole;
}*/
