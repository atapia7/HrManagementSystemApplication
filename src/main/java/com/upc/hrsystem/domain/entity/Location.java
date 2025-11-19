package com.upc.hrsystem.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "locations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String city;

    @Column
    private String state; // Estado/Provincia

    @Column
    private String country;

    @Column
    private String address; // Dirección completa opcional

    @Column
    private String postalCode;

    @Column(nullable = false)
    private LocalDateTime createAt;

    @Column(nullable = true)
    private LocalDateTime updateAt;

    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Advertisement> advertisements = new ArrayList<>();
    private String validateCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("City is required");
        }
        return city.trim();
    }

    private Location(String city, String state, String country, String address, String postalCode) {
        this.city = validateCity(city);
        this.state = state;
        this.country = country;
        this.address = address;
        this.postalCode = postalCode;
        this.createAt = LocalDateTime.now();
        this.updateAt = LocalDateTime.now();
        this.advertisements = new ArrayList<>();
    }

    public static Location create(String city, String state, String country, String address, String postalCode) {
        return new Location(city, state, country, address, postalCode);
    }
    public void update(String city, String state, String  country, String address, String postalCode) {
        this.city = city;
        this.state = state;
        this.country = country;
        this.address = address;
        this.postalCode = postalCode;
    }
    public boolean hasAdvertisements() {
        return !advertisements.isEmpty();
    }
}