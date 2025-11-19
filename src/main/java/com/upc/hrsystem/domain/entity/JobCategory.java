package com.upc.hrsystem.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "job_categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private LocalDateTime createAt;

    private LocalDateTime updateAt;

    public static JobCategory create(String name) {
        return JobCategory.builder()
                .name(name)
                .createAt(LocalDateTime.now())
                .build();
    }

    public void update(String newName) {
        this.name = newName;
        this.updateAt = LocalDateTime.now();
    }
}