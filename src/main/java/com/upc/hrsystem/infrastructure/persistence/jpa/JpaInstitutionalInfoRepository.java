package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.InstitutionalInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaInstitutionalInfoRepository
        extends JpaRepository<InstitutionalInfo, Long> {

    // Tomamos el primer registro como "config actual"
    InstitutionalInfo findTopByOrderByIdAsc();
}
