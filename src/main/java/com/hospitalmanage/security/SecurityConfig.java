package com.hospitalmanage.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // ✅ Main security configuration
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())   // ❌ Disable CSRF for REST APIs

            .authorizeHttpRequests(auth -> auth

                // ✅ Allow frontend files
                .requestMatchers(
                        "/",
                        "/index.html",
                        "/admin.html",
                        "/doctor.html",
                        "/patient.html",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/auth/**"
                ).permitAll()

                // 🔒 Protect everything else
                .anyRequest().authenticated()
            );

        return http.build();
    }

    // ✅ Password encoder (FIXES your startup error)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ✅ Authentication manager (needed for login)
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
