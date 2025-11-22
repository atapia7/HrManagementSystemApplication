package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.HiringTeam;
import com.upc.hrsystem.domain.repository.HiringTeamRepository;
import com.upc.hrsystem.infrastructure.DTOs.HiringTeam.HiringTeamFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaHiringTeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class HiringTeamRepositoryImpl implements HiringTeamRepository {

    private final JpaHiringTeamRepository jpaRepository;

    @Override
    public HiringTeam save(HiringTeam hiringTeam) {
        return jpaRepository.save(hiringTeam);
    }

    @Override
    public Optional<HiringTeam> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<HiringTeam> findByName(String name) {
        return jpaRepository.findByName(name);
    }

    @Override
    public List<HiringTeam> findAll(HiringTeamFilter filter) {
        return jpaRepository.findAll(filter);
    }

    @Override
    public List<HiringTeam> findByIsActive(boolean isActive) {
        return jpaRepository.findByIsActive(isActive);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return jpaRepository.existsByName(name);
    }
}
