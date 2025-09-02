package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Cho phép truy cập /auth/** mà không cần login
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()       // login/register
                        .requestMatchers("/reservations/book/**").hasAuthority("USER")
                        .requestMatchers("/reservations/cancel/**").authenticated() // cả user + admin
                        .requestMatchers("/reservations/confirm/**").hasAuthority("ADMIN")
                        .requestMatchers("/reservations").hasAuthority("ADMIN")
                        .anyRequest().authenticated()
                );
        return http.build();
    }
}
