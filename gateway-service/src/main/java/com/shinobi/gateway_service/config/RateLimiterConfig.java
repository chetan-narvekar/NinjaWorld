package com.shinobi.gateway_service.config;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RateLimiterConfig {

    @Bean
    public KeyResolver ipKeyResolver() {
        return exchange -> {
            var remoteAddress = exchange.getRequest().getRemoteAddress();

            if (remoteAddress == null ||
                    remoteAddress.getAddress() == null) {
                return reactor.core.publisher.Mono.just("unknown");
            }

            return reactor.core.publisher.Mono.just(
                    remoteAddress.getAddress().getHostAddress()
            );
        };
    }
}