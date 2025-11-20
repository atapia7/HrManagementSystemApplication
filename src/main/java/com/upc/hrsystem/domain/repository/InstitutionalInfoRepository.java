package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.InstitutionalInfo;

import java.util.Optional;

public interface InstitutionalInfoRepository {

    Optional<InstitutionalInfo> findCurrent();   // la última versión / registro activo

    InstitutionalInfo save(InstitutionalInfo info);
}
