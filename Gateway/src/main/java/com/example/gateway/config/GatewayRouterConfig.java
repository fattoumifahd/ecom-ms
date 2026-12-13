package com.example.gateway.config;

import com.example.gateway.filter.CustomGatewayFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class GatewayRouterConfig {
    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("productms",r -> r
                        .path("/api/product/**")
                        .filters(f -> f
                                .addRequestHeader("X-Request-Origin", "Gateway")
                                .filter(new CustomGatewayFilter())

                        )
                        .uri("lb://productms")
                )
                .route("identityms", r -> r
                        .path("/api/auth/**")
                        .filters(f -> f
                                .addRequestHeader("X-Request-Origin", "Gateway")
                                .filter(new CustomGatewayFilter())
                        )
                        .uri("lb://identityms")
                )

                .route("orderms", r-> r
                        .path("api/order/**")
                        .filters(f -> f
                                .addRequestHeader("X-Request-Origin", "Gateway")
                                .filter( new CustomGatewayFilter())
                        )
                        .uri("lb://orderms")
                )
                .build();


    }
}
