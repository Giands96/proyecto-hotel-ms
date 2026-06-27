package com.hotel.reservas.config;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignInternalAuthConfig {

    @Bean
    public RequestInterceptor internalGatewayTokenInterceptor(
            @Value("${internal.gateway-secret}") String gatewaySecret
    ) {
        return template -> template.header("X-Gateway-Token", gatewaySecret);
    }
}
