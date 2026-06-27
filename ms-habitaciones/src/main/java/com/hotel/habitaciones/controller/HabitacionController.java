package com.hotel.habitaciones.controller;

import com.hotel.habitaciones.model.Habitacion;
import com.hotel.habitaciones.security.RoleValidator;
import com.hotel.habitaciones.service.HabitacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/habitaciones")
@RequiredArgsConstructor

public class HabitacionController {

    private final HabitacionService service;

    @GetMapping
    public ResponseEntity<List<Habitacion>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<Habitacion>> listarDisponibles() {
        return ResponseEntity.ok(service.listarDisponibles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Habitacion> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Habitacion> crear(
            @RequestBody Habitacion habitacion,
            @RequestHeader("X-Auth-Rol") String rol
    ) {
        RoleValidator.requireAdmin(rol);
        return ResponseEntity.ok(service.guardar(habitacion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Habitacion> actualizar(
            @PathVariable Long id,
            @RequestBody Habitacion habitacion,
            @RequestHeader("X-Auth-Rol") String rol
    ) {
        RoleValidator.requireAdmin(rol);
        habitacion.setId(id);
        return ResponseEntity.ok(service.guardar(habitacion));
    }

    @PatchMapping("/{id}/disponibilidad")
    public ResponseEntity<Habitacion> actualizarDisponibilidad(
            @PathVariable Long id,
            @RequestParam boolean disponible,
            @RequestHeader(value = "X-Auth-Rol", required = false) String rol
    ) {
        if (rol != null) {
            RoleValidator.requireAdmin(rol);
        }
        return ResponseEntity.ok(service.actualizarDisponibilidad(id, disponible));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id,
            @RequestHeader("X-Auth-Rol") String rol
    ) {
        RoleValidator.requireAdmin(rol);
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
