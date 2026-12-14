
package com.coliber.coliber_api.dto;

import com.coliber.coliber_api.model.RolUsuario;
import com.coliber.coliber_api.model.Usuario;

import java.time.LocalDateTime;

public record UsuarioResponse(
        String idUsuario,
        String nombre,
        String correo,
        String telefono,
        String foto,
        LocalDateTime fechaRegistro,
        RolUsuario rol
) {
    public static UsuarioResponse desde(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getTelefono(),
                usuario.getFoto(),
                usuario.getFechaRegistro(),
                usuario.getRol()
        );
    }
}