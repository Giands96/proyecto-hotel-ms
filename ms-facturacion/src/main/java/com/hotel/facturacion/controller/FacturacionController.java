package com.hotel.facturacion.controller;

import com.hotel.facturacion.model.Factura;
import com.hotel.facturacion.security.RoleValidator;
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
    public ResponseEntity<Factura> generar(
            @PathVariable Long reservaId,
            @RequestHeader("X-Auth-Rol") String rol
    ) {
        RoleValidator.requireAdmin(rol);
        return ResponseEntity.ok(service.generarFactura(reservaId));
    }

    @GetMapping
    public ResponseEntity<List<Factura>> listarTodas(@RequestHeader("X-Auth-Rol") String rol) {
        RoleValidator.requireAdmin(rol);
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/mis-facturas")
    public ResponseEntity<List<Factura>> listarMisFacturas(
            @RequestHeader("X-Auth-Username") String authUsername
    ) {
        return ResponseEntity.ok(service.listarPorCliente(authUsername));
    }

    @GetMapping("/reserva/{reservaId}")
    public ResponseEntity<Factura> buscarPorReserva(
            @PathVariable Long reservaId,
            @RequestHeader(value = "X-Auth-Username", required = false) String authUsername,
            @RequestHeader(value = "X-Auth-Rol", required = false) String rol
    ) {
        Factura factura = service.buscarPorReserva(reservaId);
        if (rol != null && authUsername != null) {
            RoleValidator.requireAdminOrOwner(rol, authUsername, factura.getClienteUsername());
        }
        return ResponseEntity.ok(factura);
    }

    @PatchMapping("/{id}/cobrar")
    public ResponseEntity<Factura> cobrar(
            @PathVariable Long id,
            @RequestHeader("X-Auth-Rol") String rol
    ) {
        RoleValidator.requireAdmin(rol);
        return ResponseEntity.ok(service.cobrarFactura(id));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Factura> cancelar(
            @PathVariable Long id,
            @RequestHeader("X-Auth-Rol") String rol
    ) {
        RoleValidator.requireAdmin(rol);
        return ResponseEntity.ok(service.cancelarFactura(id));
    }

    @PatchMapping("/cancelar-por-reserva/{reservaId}")
    public ResponseEntity<Void> cancelarPorReserva(
            @PathVariable Long reservaId,
            @RequestHeader(value = "X-Auth-Rol", required = false) String rol
    ) {
        if (rol != null) {
            RoleValidator.requireAdmin(rol);
        }
        service.cancelarPorReserva(reservaId);
        return ResponseEntity.ok().build();
    }
}
