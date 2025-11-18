package com.upc.hrsystem.domain.entity;

import jakarta.persistence.*;
import jakarta.persistence.MappedSuperclass;
import lombok.*;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private LocalDateTime CreateAt;

    @Column(nullable = true)
    private LocalDateTime UpdateAt;
}