package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.HiringTeam;
import com.upc.hrsystem.infrastructure.DTOs.HiringTeam.HiringTeamFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaHiringTeamRepository extends JpaRepository<HiringTeam, Long> {
    @Query("SELECT DISTINCT ht FROM HiringTeam ht " +
            "JOIN FETCH ht.company " +
            "LEFT JOIN FETCH ht.teamLead " +
            "LEFT JOIN FETCH ht.members " +
            "WHERE LOWER(ht.name) = LOWER(:name)")
    Optional<HiringTeam> findByName(@Param("name") String name);

    @Query("SELECT DISTINCT ht FROM HiringTeam ht " +
            "JOIN FETCH ht.company " +
            "LEFT JOIN FETCH ht.teamLead " +
            "LEFT JOIN FETCH ht.members " +
            "WHERE ht.isActive = :isActive")
    List<HiringTeam> findByIsActive(@Param("isActive") boolean isActive);

    @Query("SELECT DISTINCT ht FROM HiringTeam ht " +
            "JOIN FETCH ht.company " +
            "LEFT JOIN FETCH ht.teamLead " +
            "LEFT JOIN FETCH ht.members " +
            "WHERE LOWER(ht.name) = LOWER(:name)")
    boolean existsByName(@Param("name")String name);

    @Query("SELECT DISTINCT ht FROM HiringTeam ht " +
            "JOIN FETCH ht.company " +
            "LEFT JOIN FETCH ht.teamLead " +
            "LEFT JOIN FETCH ht.members " +
            "WHERE ht.id = :id ")
    public Optional<HiringTeam> findById(@Param("id")Long id);

    @Query("SELECT DISTINCT ht FROM HiringTeam ht " +
            "JOIN FETCH ht.company " +
            "LEFT JOIN FETCH ht.teamLead " +
            "LEFT JOIN FETCH ht.members " +
            "WHERE (:#{#filter.name} IS NULL OR :#{#filter.name} = '' OR LOWER(ht.name) LIKE LOWER(CONCAT('%', :#{#filter.name}, '%'))) AND " +
            "(:#{#filter.companyId} IS NULL OR ht.company.id = :#{#filter.companyId}) AND " +
            "(:#{#filter.teamLeadId} IS NULL OR ht.teamLead.id = :#{#filter.teamLeadId}) AND " +
            "(:#{#filter.isActive} IS NULL OR ht.isActive = :#{#filter.isActive})")
    List<HiringTeam> findAll(@Param("filter") HiringTeamFilter filter);
}
