package com.upc.hrsystem.application.Company.Query;

import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.repository.CompanyRepository;
import com.upc.hrsystem.infrastructure.DTOs.Company.CompanyFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetCompanyQueryHandler {
    private final CompanyRepository repository;

    @Transactional(readOnly = true)
    public Optional<Company> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Company> findAll(CompanyFilter filter) {
        if (filter.getName() != null && filter.getName().equals("string")) {
            filter.setName("");
        }
        return repository.findAll(filter);
    }
}
