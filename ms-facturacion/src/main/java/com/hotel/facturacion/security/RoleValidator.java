package com.hotel.facturacion.security;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public final class RoleValidator {

    private RoleValidator() {
    }

    public static void requireAdmin(String rol) {
        if (!"ADMIN".equals(rol)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Operacion permitida solo para ADMIN");
        }
    }

    public static void requireAdminOrOwner(String rol, String username, String ownerUsername) {
        if ("ADMIN".equals(rol) || ownerUsername.equals(username)) {
            return;
        }

        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No puede acceder a facturas de otro cliente");
    }
}
