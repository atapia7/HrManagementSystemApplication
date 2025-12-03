package com.upc.hrsystem.infrastructure.config;

import com.upc.hrsystem.domain.repository.*;
import com.upc.hrsystem.domain.validator.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfig {

    @Bean
    public LocationValidator locationValidator(LocationRepository repository) {
        return new LocationValidator(repository);
    }

    @Bean
    public AcademicInfoValidator academicInfoValidator(AcademicInfoRepository repository, AppUserRepository appUserRepository) {
        return new AcademicInfoValidator(repository, appUserRepository);
    }

}
