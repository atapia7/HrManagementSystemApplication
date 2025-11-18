package com.upc.hrsystem.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Este es el bean que ya necesitas para BCrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Deshabilitar CSRF (común para APIs stateless)
                .csrf(csrf -> csrf.disable())

                // 2. Definir las reglas de autorización
                .authorizeHttpRequests(authorize -> authorize

                                // 3. Permite todas las URLs de Swagger sin login
                                .requestMatchers(
                                        "/swagger-ui.html",
                                        "/swagger-ui/**",
                                        "/v3/api-docs",
                                        "/v3/api-docs/**"
                                ).permitAll()

                                // 4. Permite todos tus controladores de API (para que puedas probarlos en Swagger)
                                .requestMatchers("/api/**").permitAll()

                        // 5. (Opcional) Protege cualquier otra ruta que no hayamos permitido
                        // .anyRequest().authenticated()
                );

        return http.build();
    }
}