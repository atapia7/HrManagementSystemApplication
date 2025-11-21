package com.upc.hrsystem.application.Company.Query;

import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.repository.CompanyRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class GetCompanyQueryHandler {
    private final CompanyRepository repository;

    public Optional<Company> findById(Long id) {
        return repository.findById(id);
    }

    public List<Company> findAll() {
        return repository.findAll();
    }

    public Optional<Company> findByName(String name) {
        return repository.findByName(name);
    }

    public List<Company> findByStatus(Boolean status) {
        return repository.findByStatus(status);
    }

    public List<Company> findByIndustry(String industry) {
        return repository.findByIndustry(industry);
    }
}

