package com.upc.hrsystem.infrastructure.persistence.repository;
/*
import com.upc.hrsystem.domain.entity.AppUserRole;
import com.upc.hrsystem.domain.enums.Role;
import com.upc.hrsystem.domain.repository.AppUserRoleRepository;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaAppUserRoleRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AppUserRoleRepositoryImpl implements AppUserRoleRepository {

    private final JpaAppUserRoleRepository jpaRepository;

    public AppUserRoleRepositoryImpl(JpaAppUserRoleRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<AppUserRole> findByName(Role name) {
        return jpaRepository.findByName(name);
    }

    @Override
    public AppUserRole save(AppUserRole role) {
        return jpaRepository.save(role);
    }

    @Override
    public List<AppUserRole> findAll() {
        return jpaRepository.findAll();
    }
}
*/