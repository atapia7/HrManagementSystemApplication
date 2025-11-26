package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.AppUserFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaAppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AppUserRepositoryImpl implements AppUserRepository {
    private final JpaAppUserRepository jpaRepository;

    @Override
    public AppUser save(AppUser user) {
        return jpaRepository.save(user);
    }

    @Override
    public Optional<AppUser> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<AppUser> findByEmail(String email) {
        return jpaRepository.findByEmail(email);
    }

    @Override
    public Optional<AppUser> findByUsername(String username) {
        return jpaRepository.findByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return jpaRepository.existsByUsername(username);
    }

    @Override
    public List<AppUser> findAll(AppUserFilter filter) {
        return jpaRepository.findAll(filter);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
