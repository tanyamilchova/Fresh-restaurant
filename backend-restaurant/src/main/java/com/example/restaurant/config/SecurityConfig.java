package com.example.restaurant.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class SecurityConfig {


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                //  Spring use  WebConfig CORS rules
                .cors(Customizer.withDefaults())

                //  Disable CSRF for APIs
                .csrf(AbstractHttpConfigurer::disable)

                //  Define authorization rules
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/hello", "/users").permitAll()
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}
