package com.pearcestock.option_sentry.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // for a JSON API while you're building (we'll tighten later)
                .csrf(csrf -> csrf.disable())

                // allow these endpoints without login
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/actuator/health").permitAll()
                        .requestMatchers("/api/users/**").permitAll()
                        .requestMatchers("/api/watchlists/**").permitAll()
                        .anyRequest().authenticated()
                )

                // keep defaults for everything else
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
