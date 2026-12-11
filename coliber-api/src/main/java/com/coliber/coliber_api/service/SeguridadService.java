package com.coliber.coliber_api.service;

import com.coliber.coliber_api.exception.AccesoDenegadoException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
public class SeguridadService {

    public Long obtenerIdUsuarioActual() {
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        Jwt token = (Jwt) autenticacion.getPrincipal();
        Number idUsuario = token.getClaim("idUsuario");
        return idUsuario.longValue();
    }

    public boolean esAdmin() {
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        return autenticacion.getAuthorities().stream()
                .anyMatch(permiso -> permiso.getAuthority().equals("ROLE_ADMIN"));
    }

    public void verificarPropietario(Long idPropietario) {
        if (esAdmin()) {
            return;
        }
        if (!obtenerIdUsuarioActual().equals(idPropietario)) {
            throw new AccesoDenegadoException("No tienes permiso para acceder a este recurso");
        }
    }
}