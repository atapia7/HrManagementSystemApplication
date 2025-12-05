package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.AppUserFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaAppUserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AppUserRepositoryImpl implements AppUserRepository {
    private final JpaAppUserRepository jpaRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(AppUser user) {
        // Usamos saveAndFlush para forzar persistencia inmediata durante debugging
        jpaRepository.saveAndFlush(user);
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

    @Override
    public int updateUsernameById(Long id, String username) {
        return jpaRepository.updateUsernameById(id, username);
    }

    @Override
    public int updateUsernameNative(Long id, String username) {
        String sql = "UPDATE app_users SET username = ?1 WHERE id = ?2";
        return entityManager.createNativeQuery(sql)
                .setParameter(1, username)
                .setParameter(2, id)
                .executeUpdate();
    }
}
