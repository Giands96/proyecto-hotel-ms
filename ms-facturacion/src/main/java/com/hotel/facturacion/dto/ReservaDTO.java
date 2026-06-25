package com.hotel.facturacion.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ReservaDTO {
    private Long id;
    private Long habitacionId;
    private String clienteUsername;
    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;
    private BigDecimal precioTotal;
    private String estado;
}
