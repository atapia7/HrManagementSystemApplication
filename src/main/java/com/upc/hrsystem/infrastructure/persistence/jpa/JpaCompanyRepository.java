package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.enums.IndustryType;
import com.upc.hrsystem.infrastructure.DTOs.Company.CompanyFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaCompanyRepository extends JpaRepository<Company, Long> {
    Optional<Company> findByName(String name);
    boolean existsByName(String name);
    List<Company> findByIsActive(Boolean isActive);

    @Query("SELECT c FROM Company c WHERE " +
            "(:#{#filter.name} IS NULL OR :#{#filter.name} = '' OR LOWER(c.name) LIKE LOWER(CONCAT('%', :#{#filter.name}, '%'))) AND " +
            "(:#{#filter.industryType} IS NULL OR c.industryType = :#{#filter.industryType}) AND " +
            "(:#{#filter.isActive} IS NULL OR c.isActive = :#{#filter.isActive})")
    List<Company> findAll(@Param("filter") CompanyFilter filter);
}
