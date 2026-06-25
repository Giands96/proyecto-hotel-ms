package com.hotel.notificaciones.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_RESERVAS = "reservas-queue";

    @Bean
    public Queue reservasQueue() {
        return new Queue(QUEUE_RESERVAS, true);
    }
}
