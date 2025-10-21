package com.abieldev.cinematch.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.header.writers.XXssProtectionHeaderWriter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig
{
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity, CorsConfigurationSource corsConfigurationSource) throws Exception
    {
        httpSecurity.csrf(c -> c.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .httpBasic(AbstractHttpConfigurer::disable)
                .sessionManagement(s ->
                        s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .headers(headers ->
                        headers.contentSecurityPolicy(csp ->
                            csp.policyDirectives("default-src 'self'; frame-ancestors 'none';")
                        )
                                .xssProtection(xss -> xss.headerValue(
                                                XXssProtectionHeaderWriter.HeaderValue.DISABLED
                                        )
                                )
                )
                .authorizeHttpRequests(auth -> auth
                        // Allow all requests for /api/v1/auth
                        .requestMatchers(HttpMethod.POST, "/api/v1/users/**", "/api/v1/films/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/users/**", "/api/v1/films/**").permitAll()
                        .requestMatchers(HttpMethod.PATCH, "/api/v1/users/**", "/api/v1/films/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/v1/users/**", "/api/v1/films/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/users/**", "/api/v1/films/**").permitAll()
                        // Allow all requests for swagger-ui and v3/api-docs
                        .requestMatchers("/swagger-ui/**", "v3/api-docs/**").permitAll()
                        // Only admins can create new students
                        //.requestMatchers(HttpMethod.POST, "/api/v1/students").hasAnyRole("ADMIN")
                        // Any other request must be authenticated
                        .anyRequest().authenticated()
                );

        // Build the filter chain
        return httpSecurity.build();
    }
}
