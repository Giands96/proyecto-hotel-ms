package com.hotel.facturacion.controller;

import com.hotel.facturacion.model.Factura;
import com.hotel.facturacion.service.FacturacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/facturacion")
@RequiredArgsConstructor

public class FacturacionController {

    private final FacturacionService service;

    @PostMapping("/generar/{reservaId}")
    public ResponseEntity<Factura> generar(@PathVariable Long reservaId) {
        return ResponseEntity.ok(service.generarFactura(reservaId));
    }

    @GetMapping
    public ResponseEntity<List<Factura>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/reserva/{reservaId}")
    public ResponseEntity<Factura> buscarPorReserva(@PathVariable Long reservaId) {
        return ResponseEntity.ok(service.buscarPorReserva(reservaId));
    }

    @PatchMapping("/{id}/cobrar")
    public ResponseEntity<Factura> cobrar(@PathVariable Long id) {
        return ResponseEntity.ok(service.cobrarFactura(id));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Factura> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelarFactura(id));
    }

    @PatchMapping("/cancelar-por-reserva/{reservaId}")
    public ResponseEntity<Void> cancelarPorReserva(@PathVariable Long reservaId) {
        service.cancelarPorReserva(reservaId);
        return ResponseEntity.ok().build();
    }
}
