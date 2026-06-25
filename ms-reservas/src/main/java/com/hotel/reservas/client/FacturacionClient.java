package com.hotel.reservas.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "ms-facturacion")
public interface FacturacionClient {

    @PostMapping("/api/facturacion/generar/{reservaId}")
    void generarFactura(@PathVariable("reservaId") Long reservaId);

    @PatchMapping("/api/facturacion/cancelar-por-reserva/{reservaId}")
    void cancelarFacturaPorReserva(@PathVariable("reservaId") Long reservaId);
}
