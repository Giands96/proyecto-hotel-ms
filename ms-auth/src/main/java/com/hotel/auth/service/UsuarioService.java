package com.hotel.auth.service;

import com.hotel.auth.dto.UsuarioResponse;
import com.hotel.auth.model.Usuario;
import com.hotel.auth.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioResponse getUsuarioByUsername(String username) {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario no encontrado"
                ));

        return new UsuarioResponse(usuario.getUsername(), usuario.getEmail(), usuario.getRol());
    }

    public List<UsuarioResponse> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(usuario -> new UsuarioResponse(usuario.getUsername(), usuario.getEmail(), usuario.getRol()))
                .toList();
    }

}
