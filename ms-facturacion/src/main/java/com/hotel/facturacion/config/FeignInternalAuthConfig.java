package com.hotel.facturacion.config;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignInternalAuthConfig {

    @Bean
    // Este interceptor agrega un encabezado "X-Gateway-Token" con el valor del secreto del gateway a todas las solicitudes Feign.
    public RequestInterceptor internalGatewayTokenInterceptor(
            @Value("${internal.gateway-secret}") String gatewaySecret
    ) {
        return template -> template.header("X-Gateway-Token", gatewaySecret);
    }
}
