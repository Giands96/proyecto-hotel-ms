package com.hotel.auth.controller;

import com.hotel.auth.dto.UsuarioResponse;
import com.hotel.auth.security.JwtUtil;
import com.hotel.auth.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UsuarioService usuarioService;
    private final JwtUtil jwtUtil;

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarUsuarios(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader
    ) {
        validarAdmin(authHeader);
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }

    @GetMapping("/{username}")
    public ResponseEntity<UsuarioResponse> getUserByUsername(@PathVariable("username") String username) {

        UsuarioResponse usuarioResponse = usuarioService.getUsuarioByUsername(username);
        return ResponseEntity.ok(usuarioResponse);
    }

    private void validarAdmin(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token requerido");
        }

        String token = authHeader.substring(7);

        if (!jwtUtil.validateToken(token)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token invalido");
        }

        String rol = jwtUtil.extractRol(token);

        if (!"ADMIN".equals(rol)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo ADMIN puede listar usuarios");
        }
    }

}
