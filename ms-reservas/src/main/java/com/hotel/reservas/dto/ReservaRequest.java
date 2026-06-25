package com.hotel.reservas.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ReservaRequest {
    private Long habitacionId;
    private String clienteUsername;
    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;
}
