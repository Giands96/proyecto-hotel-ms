package com.hotel.facturacion.gateway;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class GatewayFilter extends OncePerRequestFilter {

    private final String gatewayKey;

    public GatewayFilter(@Value("${internal.gateway-secret}") String gatewayKey) {
        this.gatewayKey = gatewayKey;
    }

    // verifica que el gatewayKey enviado en el header X-Gateway-Token sea igual al configurado en la aplicacion, si no lo es, retorna un 401 Unauthorized
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = request.getHeader("X-Gateway-Token");

        if (!gatewayKey.equals(token)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Acceso permitido solo via gateway");
            return;
        }

        filterChain.doFilter(request, response);

    }
}
