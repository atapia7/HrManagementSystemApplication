package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaCompanyRepository extends JpaRepository<Company, Long> {
    Optional<Company> findByName(String name);
    boolean existsByName(String name);
    List<Company> findByStatus(Boolean status);
    List<Company> findByIndustry(String industry);
}

