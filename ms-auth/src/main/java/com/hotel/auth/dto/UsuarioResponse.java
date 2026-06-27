package com.hotel.auth.dto;

import jakarta.persistence.Column;

public record UsuarioResponse(
        String username,
        String email,
        String rol
) { }
