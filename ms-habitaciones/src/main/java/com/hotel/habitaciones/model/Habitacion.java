package com.hotel.habitaciones.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "habitaciones")
public class Habitacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numero;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private BigDecimal precioPorNoche;

    @Column(nullable = false)
    private Integer capacidad;

    private String descripcion;

    @Column(nullable = false)
    private Boolean disponible = true;

    private String imagen;
}
