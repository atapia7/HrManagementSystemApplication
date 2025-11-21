package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.HiringTeam;

import java.util.List;
import java.util.Optional;

public interface HiringTeamRepository {
    HiringTeam save(HiringTeam hiringTeam);
    Optional<HiringTeam> findById(Long id);
    Optional<HiringTeam> findByName(String name);
    List<HiringTeam> findAll();
    List<HiringTeam> findByIsActive(boolean isActive);
    void deleteById(Long id);
    boolean existsByName(String name);
}
