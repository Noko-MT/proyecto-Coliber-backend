package com.coliber.coliber_api.service;

import com.coliber.coliber_api.exception.AccesoDenegadoException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
public class SeguridadService {

    public String obtenerIdUsuarioActual() {
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        Jwt token = (Jwt) autenticacion.getPrincipal();
        return token.getClaimAsString("idUsuario");
    }

    public boolean esAdmin() {
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        return autenticacion.getAuthorities().stream()
                .anyMatch(permiso -> permiso.getAuthority().equals("ROLE_ADMIN"));
    }

    public void verificarPropietario(String idPropietario) {
        if (esAdmin()) {
            return;
        }
        if (!obtenerIdUsuarioActual().equals(idPropietario)) {
            throw new AccesoDenegadoException("No tienes permiso para acceder a este recurso");
        }
    }
}