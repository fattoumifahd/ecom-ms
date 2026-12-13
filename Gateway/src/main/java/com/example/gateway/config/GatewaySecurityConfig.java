package com.example.gateway.config;


import org.springframework.context.annotation.Bean;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtGrantedAuthoritiesConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
@Component
public class GatewaySecurityConfig {

    @Bean
    public SecurityWebFilterChain securityFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(ex -> ex
                                .pathMatchers(HttpMethod.OPTIONS).permitAll()
                                .pathMatchers("/actuator/health").permitAll()
                                .pathMatchers(HttpMethod.POST,"/api/auth/login").permitAll()
                                .pathMatchers("/api/auth/register").permitAll()
                                .pathMatchers("/api/inventory/delete/").hasRole("SELLER")
                                .pathMatchers("/api/auth/register/staff").hasRole("ADMIN")
                                .pathMatchers("/api/inventory/**").hasAnyRole("ADMIN","SELLER")
                        .pathMatchers("/api/product/**").permitAll()
                                .pathMatchers("/api/order/**").authenticated()
                                .anyExchange().denyAll()
                )
                .oauth2ResourceServer(oauth -> oauth
                    .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthConverter())))
                .build();

    }

    private Converter<Jwt, Mono<AbstractAuthenticationToken>> jwtAuthConverter() {
        var granted = new JwtGrantedAuthoritiesConverter();
        granted.setAuthoritiesClaimName("role");
        granted.setAuthorityPrefix("ROLE_");

        var converter = new ReactiveJwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(
                new ReactiveJwtGrantedAuthoritiesConverterAdapter(granted));
        return converter;
    }
}
