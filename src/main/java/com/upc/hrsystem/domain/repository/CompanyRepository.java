package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.infrastructure.DTOs.Company.CompanyFilter;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository {
    Company save(Company company);
    Optional<Company> findById(Long id);
    List<Company> findAll(CompanyFilter filter);
    void deleteById(Long id);
    Optional<Company> findByName(String name);
    boolean existsByName(String name);
    List<Company> findByisActive(Boolean isActive);
}

