package com.hotel.reservas.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hotel.reservas.client.FacturacionClient;
import com.hotel.reservas.client.HabitacionClient;
import com.hotel.reservas.config.RabbitMQConfig;
import com.hotel.reservas.dto.ReservaRequest;
import com.hotel.reservas.model.Reserva;
import com.hotel.reservas.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReservaService {

    private final ReservaRepository repository;
    private final HabitacionClient habitacionClient;
    private final FacturacionClient facturacionClient;
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public Reserva crearReserva(ReservaRequest request) {
        HabitacionClient.HabitacionDTO habitacion = habitacionClient.buscarPorId(request.getHabitacionId());

        if (!habitacion.getDisponible()) {
            throw new RuntimeException("La habitación no está disponible");
        }


        long noches = ChronoUnit.DAYS.between(request.getFechaIngreso(), request.getFechaSalida());
        BigDecimal precioTotal = habitacion.getPrecioPorNoche().multiply(BigDecimal.valueOf(noches));

        Reserva reserva = new Reserva();
        reserva.setHabitacionId(request.getHabitacionId());
        reserva.setClienteUsername(request.getClienteUsername());
        reserva.setFechaIngreso(request.getFechaIngreso());
        reserva.setFechaSalida(request.getFechaSalida());
        reserva.setPrecioTotal(precioTotal);
        reserva.setEstado("CONFIRMADA");

        habitacionClient.actualizarDisponibilidad(request.getHabitacionId(), false);

        Reserva saved = repository.save(reserva);

        try {
            Map<String, Object> datos = new LinkedHashMap<>();
            datos.put("reservaId", saved.getId());
            datos.put("cliente", saved.getClienteUsername());
            datos.put("habitacion", habitacion.getNumero());
            datos.put("fechaIngreso", saved.getFechaIngreso().toString());
            datos.put("fechaSalida", saved.getFechaSalida().toString());
            datos.put("precioTotal", saved.getPrecioTotal());
            String mensaje = objectMapper.writeValueAsString(datos);
            rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE_RESERVAS, mensaje);
            log.info("Reserva {} publicada en RabbitMQ", saved.getId());
        } catch (JsonProcessingException e) {
            log.error("Error serializando mensaje RabbitMQ: {}", e.getMessage());
        }

        return saved;
    }

    public List<Reserva> listarTodas() { return repository.findAll(); }

    public List<Reserva> listarPorEstado(String estado) {
        return repository.findByEstado(estado);
    }

    public List<Reserva> listarPorCliente(String username) {
        return repository.findByClienteUsername(username);
    }

    public Reserva buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
    }

    public Reserva actualizarFechas(Long id, ReservaRequest request) {
        Reserva reserva = buscarPorId(id);
        long noches = ChronoUnit.DAYS.between(request.getFechaIngreso(), request.getFechaSalida());
        if (noches <= 0) throw new RuntimeException("La fecha de salida debe ser posterior a la de ingreso");
        reserva.setFechaIngreso(request.getFechaIngreso());
        reserva.setFechaSalida(request.getFechaSalida());
        HabitacionClient.HabitacionDTO habitacion = habitacionClient.buscarPorId(reserva.getHabitacionId());
        BigDecimal precioTotal = habitacion.getPrecioPorNoche().multiply(BigDecimal.valueOf(noches));
        reserva.setPrecioTotal(precioTotal);
        return repository.save(reserva);
    }

    public Reserva cancelar(Long id) {
        Reserva reserva = buscarPorId(id);
        try {
            habitacionClient.actualizarDisponibilidad(reserva.getHabitacionId(), true);
        } catch (Exception e) {
            log.error("Error al liberar habitacion {}: {}", reserva.getHabitacionId(), e.getMessage());
            throw new RuntimeException("No se pudo liberar la habitación: " + e.getMessage());
        }
        reserva.setEstado("CANCELADA");
        Reserva saved = repository.save(reserva);

        try {
            facturacionClient.cancelarFacturaPorReserva(saved.getId());
            log.info("Factura cancelada para reserva {}", saved.getId());
        } catch (Exception e) {
            log.warn("No se pudo cancelar la factura: {}", e.getMessage());
        }

        return saved;
    }
}
