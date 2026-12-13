package com.example.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;


public class CustomGatewayFilter implements GatewayFilter {
    private static final Logger logger = LoggerFactory.getLogger(CustomGatewayFilter.class);
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
       return chain.filter(exchange)
               .then(Mono.fromRunnable(() -> {
                   logger.info(exchange.getRequest().getURI().getPath());
                   logger.info("CustomGatewayFilter : traitement apres le filter");
               }));
    }


}
