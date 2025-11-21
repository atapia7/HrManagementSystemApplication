package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.repository.CompanyRepository;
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
    public List<Company> findAll() {
        return jpaRepository.findAll();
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
    public List<Company> findByStatus(Boolean status) {
        return jpaRepository.findByStatus(status);
    }

    @Override
    public List<Company> findByIndustry(String industry) {
        return jpaRepository.findByIndustry(industry);
    }
}

