package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.repository.CompanyRepository;
import com.upc.hrsystem.infrastructure.DTOs.Company.CompanyFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaCompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CompanyRepositoryImpl implements CompanyRepository {

    private final JpaCompanyRepository jpaRepository;

    @Override
    public Company save(Company company) {
        return jpaRepository.save(company);
    }

    @Override
    public Optional<Company> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Company> findAll(CompanyFilter filter) {
        return jpaRepository.findAll(filter);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public Optional<Company> findByName(String name) {
        return jpaRepository.findByName(name);
    }

    @Override
    public boolean existsByName(String name) {
        return jpaRepository.existsByName(name);
    }

    @Override
    public List<Company> findByisActive(Boolean isActive) {
        return jpaRepository.findByIsActive(isActive);
    }

}

