
package com.coliber.coliber_api.dto;

public record LoginResponse(
        String token,
        String tipo,
        UsuarioResponse usuario
) {
}