package com.hotel.reservas.client;

import lombok.Data;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.math.BigDecimal;

@FeignClient(name = "ms-habitaciones")
public interface HabitacionClient {

    @GetMapping("/api/habitaciones/{id}")
    HabitacionDTO buscarPorId(@PathVariable("id") Long id);

    @PatchMapping("/api/habitaciones/{id}/disponibilidad")
    HabitacionDTO actualizarDisponibilidad(@PathVariable("id") Long id, @RequestParam("disponible") boolean disponible);

    @Data
    class HabitacionDTO {
        private Long id;
        private String numero;
        private String tipo;
        private BigDecimal precioPorNoche;
        private Boolean disponible;
    }
}
