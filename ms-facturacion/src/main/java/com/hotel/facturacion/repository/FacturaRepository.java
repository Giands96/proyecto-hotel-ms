package com.hotel.facturacion.repository;

import com.hotel.facturacion.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FacturaRepository extends JpaRepository<Factura, Long> {
    Optional<Factura> findByReservaId(Long reservaId);
    List<Factura> findByClienteUsername(String clienteUsername);
}
