package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.IndustryType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "companies", indexes = {
    @Index(name = "idx_company_name", columnList = "name"),
    @Index(name = "idx_company_active", columnList = "isActive")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200, unique = true)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 100)
    private String website;

    @Column(length = 50)
    private String phoneNumber;

    @Column(length = 100)
    private String email;

    @Column(length = 500)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private IndustryType industryType;

    @Column
    private Integer numberOfEmployees;

    @Column
    private Integer foundedYear;

    @Column(nullable = false)
    private boolean isActive;

    @Column(length = 500)
    private String logoPath;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Advertisement> advertisements = new ArrayList<>();

    private Company(String name, String description, String website, String phoneNumber,
                   String email, String address, IndustryType industryType,
                   Integer numberOfEmployees, Integer foundedYear, String logoPath) {
        this.name = name;
        this.description = description;
        this.website = website;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
        this.industryType = industryType;
        this.numberOfEmployees = numberOfEmployees;
        this.foundedYear = foundedYear;
        this.isActive = true;
        this.logoPath = logoPath;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
        this.advertisements = new ArrayList<>();
    }

    public static Company create(String name, String description, String website,
                                String phoneNumber, String email, String address,
                                IndustryType industryType, Integer numberOfEmployees,
                                Integer foundedYear, String logoPath) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name is required");
        }
        return new Company(name, description, website, phoneNumber, email, address,
                         industryType, numberOfEmployees, foundedYear, logoPath);
    }

    public void update(String name, String description, String website, String phoneNumber,
                      String email, String address, IndustryType industryType,
                      Integer numberOfEmployees, Integer foundedYear, String logoPath) {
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
        if (industryType != null) {
            this.industryType = industryType;
        }
        if (numberOfEmployees != null) {
            this.numberOfEmployees = numberOfEmployees;
        }
        if (foundedYear != null) {
            this.foundedYear = foundedYear;
        }
        if (logoPath != null) {
            this.logoPath = logoPath;
        }
        this.updatedAt = LocalDateTime.now();
    }

    public void activate() {
        this.isActive = true;
        this.updatedAt = LocalDateTime.now();
    }

    public void deactivate() {
        this.isActive = false;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean hasAdvertisements() {
        return !advertisements.isEmpty();
    }
}
