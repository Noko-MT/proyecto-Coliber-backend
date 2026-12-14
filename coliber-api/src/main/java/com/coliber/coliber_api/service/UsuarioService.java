
package com.coliber.coliber_api.service;

import com.coliber.coliber_api.dto.UsuarioActualizacionRequest;
import com.coliber.coliber_api.model.Usuario;
import com.coliber.coliber_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarPorId(String id) {
        return usuarioRepository.findById(id);
    }

    public Optional<Usuario> actualizarUsuario(
            String id,
            UsuarioActualizacionRequest datosActualizados) {

        Optional<Usuario> existenteOpt = usuarioRepository.findById(id);

        if (existenteOpt.isEmpty()) {
            return Optional.empty();
        }

        Optional<Usuario> usuarioConCorreo =
                usuarioRepository.findByCorreo(datosActualizados.correo());

        if (usuarioConCorreo.isPresent()
                && !usuarioConCorreo.get().getIdUsuario().equals(id)) {
            throw new IllegalArgumentException(
                    "El correo ya está registrado por otro usuario");
        }

        Usuario usuario = existenteOpt.get();

        usuario.setNombre(datosActualizados.nombre());
        usuario.setCorreo(datosActualizados.correo());
        usuario.setTelefono(datosActualizados.telefono());
        usuario.setFoto(datosActualizados.foto());

        return Optional.of(usuarioRepository.save(usuario));
    }

    public boolean eliminarUsuario(String id) {
        if (!usuarioRepository.existsById(id)) {
            return false;
        }

        usuarioRepository.deleteById(id);
        return true;
    }
}