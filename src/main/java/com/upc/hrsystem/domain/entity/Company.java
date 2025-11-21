package com.upc.hrsystem.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "companies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime createAt;

    @Column(nullable = true)
    private LocalDateTime updateAt;

    @Column(nullable = false, length = 200, unique = true)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(length = 100)
    private String website;

    @Column(length = 50)
    private String phoneNumber;

    @Column(length = 100)
    private String email;

    @Column(length = 500)
    private String address;

    @Column(length = 100)
    private String industry;

    @Column
    private Integer numberOfEmployees;

    @Column(nullable = false)
    private Boolean status;

    @Column(length = 500)
    private String logoPath;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Advertisement> advertisements = new ArrayList<>();

    private Company(String name, String description, String website, String phoneNumber, String email, String address, String industry, Integer numberOfEmployees, Boolean status, String logoPath) {
        this.name = name;
        this.description = description;
        this.website = website;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
        this.industry = industry;
        this.numberOfEmployees = numberOfEmployees;
        this.status = status;
        this.logoPath = logoPath;
        this.createAt = LocalDateTime.now();
        this.updateAt = null;
        this.advertisements = new ArrayList<>();
    }

    public static Company create(String name, String description, String website, String phoneNumber, String email, String address, String industry, Integer numberOfEmployees, Boolean status, String logoPath) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name is required");
        }
        if (status == null) {
            status = true;
        }
        return new Company(name, description, website, phoneNumber, email, address, industry, numberOfEmployees, status, logoPath);
    }

    public void update(String name, String description, String website, String phoneNumber, String email, String address, String industry, Integer numberOfEmployees, Boolean status, String logoPath) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
        if (description != null) {
            this.description = description;
        }
        if (website != null) {
            this.website = website;
        }
        if (phoneNumber != null) {
            this.phoneNumber = phoneNumber;
        }
        if (email != null) {
            this.email = email;
        }
        if (address != null) {
            this.address = address;
        }
        if (industry != null) {
            this.industry = industry;
        }
        if (numberOfEmployees != null) {
            this.numberOfEmployees = numberOfEmployees;
        }
        if (status != null) {
            this.status = status;
        }
        if (logoPath != null) {
            this.logoPath = logoPath;
        }
        this.updateAt = LocalDateTime.now();
    }

    public boolean hasAdvertisements() {
        return !advertisements.isEmpty();
    }
}

