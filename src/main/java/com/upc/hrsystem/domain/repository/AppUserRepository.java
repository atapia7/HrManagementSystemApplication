package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.*;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.AppUserFilter;

import java.util.List;
import java.util.Optional;

public interface AppUserRepository {
    void save(AppUser user);
    Optional<AppUser> findById(Long id);
    Optional<AppUser> findByEmail(String email);
    Optional<AppUser> findByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    List<AppUser> findAll(AppUserFilter filter);
    void deleteById(Long id);
    int updateUsernameById(Long id, String username);
    int updateUsernameNative(Long id, String username);
}
