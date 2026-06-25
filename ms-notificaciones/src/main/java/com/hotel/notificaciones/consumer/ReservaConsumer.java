package com.hotel.notificaciones.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ReservaConsumer {

    @RabbitListener(queues = "reservas-queue")
    public void procesarReserva(String mensaje) {
        log.info("=== NOTIFICACION RECIBIDA ===");
        log.info("Mensaje de RabbitMQ: {}", mensaje);
        log.info("Enviando confirmacion de reserva al cliente...");
        log.info("==============================");
    }
}
