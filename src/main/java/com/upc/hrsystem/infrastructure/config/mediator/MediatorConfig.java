package com.upc.hrsystem.infrastructure.config.mediator;

import io.github.jkratz55.mediator.core.Mediator;
import io.github.jkratz55.mediator.core.Registry;
import io.github.jkratz55.mediator.spring.SpringMediator;
import io.github.jkratz55.mediator.spring.SpringRegistry;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MediatorConfig {

    @Bean
    public Registry registry(ApplicationContext applicationContext) {
        return new SpringRegistry(applicationContext);
    }

    @Bean
    public Mediator mediator(Registry registry) {
        return new SpringMediator(registry);
    }
}
