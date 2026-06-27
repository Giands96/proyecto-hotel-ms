package com.hotel.facturacion.service;

import com.hotel.facturacion.client.ReservaClient;
import com.hotel.facturacion.model.Factura;
import com.hotel.facturacion.model.Factura.EstadoFactura;
import com.hotel.facturacion.repository.FacturaRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class FacturacionService {

    private final FacturaRepository repository;
    private final ReservaClient reservaClient;

    @CircuitBreaker(name = "reservas-service", fallbackMethod = "fallbackGenerarFactura")
    public Factura generarFactura(Long reservaId) {
        if (repository.findByReservaId(reservaId).isPresent()) {
            throw new RuntimeException("La factura para esta reserva ya fue generada");
        }

        ReservaClient.ReservaDTO reserva = reservaClient.buscarPorId(reservaId);

        BigDecimal subtotal = reserva.getPrecioTotal();
        BigDecimal igv = subtotal.multiply(new BigDecimal("0.18"));
        BigDecimal total = subtotal.add(igv);

        Factura factura = new Factura();
        factura.setReservaId(reservaId);
        factura.setClienteUsername(reserva.getClienteUsername());
        factura.setSubtotal(subtotal);
        factura.setIgv(igv);
        factura.setTotal(total);
        factura.setEstado(EstadoFactura.PENDIENTE);

        return repository.save(factura);
    }

    public Factura fallbackGenerarFactura(Long reservaId, Throwable t) {
        log.error("Circuit breaker activado para reserva {}: {}", reservaId, t.getMessage());
        throw new RuntimeException("Servicio de reservas no disponible. Intente más tarde.");
    }

    public List<Factura> listarTodas() { return repository.findAll(); }

    public List<Factura> listarPorCliente(String username) {
        return repository.findByClienteUsername(username);
    }

    public Factura buscarPorReserva(Long reservaId) {
        return repository.findByReservaId(reservaId)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada"));
    }

    public Factura cobrarFactura(Long id) {
        Factura factura = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada"));
        if (factura.getEstado() != EstadoFactura.PENDIENTE) {
            throw new RuntimeException("Solo se puede cobrar una factura en estado PENDIENTE");
        }
        factura.setEstado(EstadoFactura.PAGADA);
        return repository.save(factura);
    }

    public Factura cancelarFactura(Long id) {
        Factura factura = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada"));
        if (factura.getEstado() != EstadoFactura.PENDIENTE) {
            throw new RuntimeException("Solo se puede cancelar una factura en estado PENDIENTE");
        }
        factura.setEstado(EstadoFactura.CANCELADA);
        return repository.save(factura);
    }

    public void cancelarPorReserva(Long reservaId) {
        repository.findByReservaId(reservaId).ifPresent(factura -> {
            if (factura.getEstado() == EstadoFactura.PENDIENTE) {
                factura.setEstado(EstadoFactura.CANCELADA);
                repository.save(factura);
                log.info("Factura {} cancelada por cancelación de reserva {}", factura.getId(), reservaId);
            }
        });
    }
}
