package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.HiringTeam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaHiringTeamRepository extends JpaRepository<HiringTeam, Long> {
    
    Optional<HiringTeam> findByName(String name);
    
    List<HiringTeam> findByIsActive(boolean isActive);
    
    boolean existsByName(String name);
    
    @Query("SELECT ht FROM HiringTeam ht WHERE ht.isActive = true ORDER BY ht.name")
    List<HiringTeam> findAllActiveTeams();
}
