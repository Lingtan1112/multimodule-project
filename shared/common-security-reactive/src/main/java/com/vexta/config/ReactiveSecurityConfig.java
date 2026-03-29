package com.vexta.config;

import com.vexta.filter.JwtReactiveAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
@Order(-1)
public class ReactiveSecurityConfig {

    @Bean
    public JwtReactiveAuthenticationFilter jwtReactiveAuthenticationFilter() {
        return new JwtReactiveAuthenticationFilter();
    }

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http,
                                                            JwtReactiveAuthenticationFilter jwtFilter) {
        System.out.println(">>>>>> LOADING MY GATEWAY SECURITY CONFIG <<<<<<");
        return http
                // 1. COMPLETELY DISABLE CSRF
                .csrf(ServerHttpSecurity.CsrfSpec::disable)

                // 2. DISABLE FORM LOGIN (Prevents the 302 Redirect we saw earlier)
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)

                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers("/api/auth-service/auth/**").permitAll()
                        .pathMatchers("/actuator/**").permitAll()
                        .pathMatchers("/api/monitoring-service/**").permitAll()
                        .pathMatchers("/actuator/health/**", "/actuator/info/**").permitAll()
                        .pathMatchers("/v3/api-docs/**", "/api-docs/**", "/swagger-ui/**").permitAll()
                        .anyExchange().authenticated()
                )
                // 3. ADD YOUR JWT FILTER
                .addFilterBefore(jwtFilter, SecurityWebFiltersOrder.AUTHENTICATION)
                .build();
    }

}