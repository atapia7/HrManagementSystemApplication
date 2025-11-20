package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.*;
import jakarta.persistence.Id;

import java.util.List;
import java.util.Optional;

public interface AppUserRepository {
    AppUser save(AppUser user);
    Optional<AppUser> findById(Long id);
    Optional<AppUser> findByEmail(String email);
    Optional<AppUser> findByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    List<AppUser> findAll();
    void deleteById(Long id);
}
