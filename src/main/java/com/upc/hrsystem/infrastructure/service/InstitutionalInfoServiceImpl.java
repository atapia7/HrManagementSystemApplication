package com.upc.hrsystem.infrastructure.service;

import com.upc.hrsystem.domain.entity.InstitutionalInfo;
import com.upc.hrsystem.domain.repository.InstitutionalInfoRepository;
import com.upc.hrsystem.domain.service.InstitutionalInfoService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class InstitutionalInfoServiceImpl implements InstitutionalInfoService {

    private final InstitutionalInfoRepository repository;

    public InstitutionalInfoServiceImpl(InstitutionalInfoRepository repository) {
        this.repository = repository;
    }

    @Override
    public InstitutionalInfo getCurrent() {
        return repository.findCurrent()
                .orElseGet(() -> {
                    // Si no existe, creamos un registro por defecto
                    InstitutionalInfo info = new InstitutionalInfo();
                    info.setCompanyName("Mi Empresa");
                    info.setSlogan("Slogan de ejemplo");
                    info.setDescription("Descripción institucional por defecto");
                    info.setPrimaryColor("#0052CC");
                    info.setSecondaryColor("#FF9800");
                    info.setContactEmail("contacto@miempresa.com");
                    info.setContactPhone("000-000-000");
                    info.setAddress("Lima, Perú");
                    info.setCreatedAt(LocalDateTime.now());
                    info.setUpdatedAt(LocalDateTime.now());
                    return repository.save(info);
                });
    }

    @Override
    public InstitutionalInfo update(InstitutionalInfo updated) {
        InstitutionalInfo current = getCurrent();

        current.setCompanyName(updated.getCompanyName());
        current.setSlogan(updated.getSlogan());
        current.setDescription(updated.getDescription());
        current.setLogoUrl(updated.getLogoUrl());
        current.setPrimaryColor(updated.getPrimaryColor());
        current.setSecondaryColor(updated.getSecondaryColor());
        current.setContactEmail(updated.getContactEmail());
        current.setContactPhone(updated.getContactPhone());
        current.setAddress(updated.getAddress());
        current.setUpdatedAt(LocalDateTime.now());

        return repository.save(current);
    }
}
