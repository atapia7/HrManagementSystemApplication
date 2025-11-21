package com.upc.hrsystem.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "locations", indexes = {
    @Index(name = "idx_location_city", columnList = "city"),
    @Index(name = "idx_location_country", columnList = "country")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(length = 100)
    private String state;

    @Column(length = 100)
    private String country;

    @Column(length = 500)
    private String address;

    @Column(length = 20)
    private String postalCode;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Advertisement> advertisements = new ArrayList<>();

    private Location(String city, String state, String country, String address, String postalCode) {
        this.city = validateCity(city);
        this.state = state;
        this.country = country;
        this.address = address;
        this.postalCode = postalCode;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
        this.advertisements = new ArrayList<>();
    }

    public static Location create(String city, String state, String country,
                                 String address, String postalCode) {
        return new Location(city, state, country, address, postalCode);
    }

    public void update(String city, String state, String country,
                      String address, String postalCode) {
        if (city != null && !city.trim().isEmpty()) {
            this.city = validateCity(city);
        }
        if (state != null) {
            this.state = state;
        }
        if (country != null) {
            this.country = country;
        }
        if (address != null) {
            this.address = address;
        }
        if (postalCode != null) {
            this.postalCode = postalCode;
        }
        this.updatedAt = LocalDateTime.now();
    }

    public boolean hasAdvertisements() {
        return !advertisements.isEmpty();
    }

    private String validateCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("City is required");
        }
        return city.trim();
    }
}