package com.hotel.reservas.controller;

import com.hotel.reservas.dto.ReservaRequest;
import com.hotel.reservas.model.Reserva;
import com.hotel.reservas.service.ReservaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservas")
@RequiredArgsConstructor

public class ReservaController {

    private final ReservaService service;

    @PostMapping
    public ResponseEntity<Reserva> crear(@RequestBody ReservaRequest request) {
        return ResponseEntity.ok(service.crearReserva(request));
    }

    @GetMapping
    public ResponseEntity<List<Reserva>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/activas")
    public ResponseEntity<List<Reserva>> listarActivas() {
        return ResponseEntity.ok(service.listarPorEstado("CONFIRMADA"));
    }

    @GetMapping("/cliente/{username}")
    public ResponseEntity<List<Reserva>> listarPorCliente(@PathVariable String username) {
        return ResponseEntity.ok(service.listarPorCliente(username));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reserva> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reserva> actualizarFechas(@PathVariable Long id, @RequestBody ReservaRequest request) {
        return ResponseEntity.ok(service.actualizarFechas(id, request));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Reserva> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelar(id));
    }
}
