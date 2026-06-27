package com.hotel.habitaciones.security;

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
}
