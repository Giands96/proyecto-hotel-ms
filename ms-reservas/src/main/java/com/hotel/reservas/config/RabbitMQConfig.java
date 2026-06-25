package com.hotel.reservas.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_RESERVAS = "reservas-queue";
}
