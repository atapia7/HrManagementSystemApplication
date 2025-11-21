package com.upc.hrsystem.domain.service;

import com.upc.hrsystem.domain.entity.InstitutionalInfo;

public interface InstitutionalInfoService {

    InstitutionalInfo getCurrent();

    InstitutionalInfo update(InstitutionalInfo updated);
}
