package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.AppUserFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaAppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByEmail(String email);
    Optional<AppUser> findByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

    @Query("SELECT u FROM AppUser u " +
            "LEFT JOIN u.roles r " +
            "WHERE (:#{#filter.email} IS NULL OR :#{#filter.email} = '' OR LOWER(u.email) LIKE LOWER(CONCAT('%', :#{#filter.email}, '%'))) AND " +
            "(:#{#filter.username} IS NULL OR :#{#filter.username} = '' OR LOWER(u.username) LIKE LOWER(CONCAT('%', :#{#filter.username}, '%'))) AND " +
            "(:#{#filter.gender} IS NULL OR u.gender = :#{#filter.gender}) AND " +
            "(:#{#filter.enabled} IS NULL OR u.enabled = :#{#filter.enabled}) AND " +
            "(:#{#filter.role} IS NULL OR :#{#filter.role} MEMBER OF u.roles)")
    List<AppUser> findAll(@Param("filter") AppUserFilter filter);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE AppUser u SET u.username = :username WHERE u.id = :id")
    int updateUsernameById(@Param("id") Long id, @Param("username") String username);
}
