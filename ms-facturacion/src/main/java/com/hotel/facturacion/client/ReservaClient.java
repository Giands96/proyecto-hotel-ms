package com.hotel.facturacion.client;

import lombok.Data;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.math.BigDecimal;
import java.time.LocalDate;

@FeignClient(name = "ms-reservas")
public interface ReservaClient {
    @GetMapping("/api/reservas/{id}")
    ReservaDTO buscarPorId(@PathVariable("id") Long id);

    @Data
    class ReservaDTO {
        private Long id;
        private Long habitacionId;
        private String clienteUsername;
        private LocalDate fechaIngreso;
        private LocalDate fechaSalida;
        private BigDecimal precioTotal;
        private String estado;
    }
}
