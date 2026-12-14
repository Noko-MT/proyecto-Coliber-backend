package com.coliber.coliber_api.service;

import com.coliber.coliber_api.exception.RecursoNoEncontradoException;
import com.coliber.coliber_api.model.Administrador;
import com.coliber.coliber_api.model.RolUsuario;
import com.coliber.coliber_api.model.Usuario;
import com.coliber.coliber_api.repository.AdministradorRepository;
import com.coliber.coliber_api.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AdministradorService {

    private final AdministradorRepository administradorRepository;
    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AdministradorService(AdministradorRepository administradorRepository,
                                UsuarioRepository usuarioRepository) {
        this.administradorRepository = administradorRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Administrador> listar() {
        return administradorRepository.findAll();
    }

    public Optional<Administrador> buscarPorId(String idUsuario) {
        return administradorRepository.findById(idUsuario);
    }

    @Transactional
    public Administrador crear(Administrador administrador) {
        if (administrador == null || administrador.getUsuario() == null) {
            throw new IllegalArgumentException("El administrador debe tener un usuario asociado");
        }

        Usuario usuario = administrador.getUsuario();
        if (usuario.getIdUsuario() == null) {
            usuario.setIdUsuario(UUID.randomUUID().toString());
            if (usuario.getCorreo() == null || usuario.getCorreo().isBlank()) {
                throw new IllegalArgumentException("El correo del usuario es obligatorio");
            }
            if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
                throw new IllegalArgumentException("Ya existe un usuario con ese correo");
            }
            if (usuario.getContrasena() == null || usuario.getContrasena().isBlank()) {
                throw new IllegalArgumentException("La contraseña del usuario es obligatoria");
            }
            usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
            usuario.setRol(RolUsuario.ADMIN);
            usuario = usuarioRepository.save(usuario);
        } else {
            String usuarioId = usuario.getIdUsuario();
            usuario = usuarioRepository.findById(usuarioId)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "No existe el usuario con id_usuario " + usuarioId));
            usuario.setRol(RolUsuario.ADMIN);
        }

        administrador.setUsuario(usuario);
        administrador.setIdUsuario(null);
        return administradorRepository.save(administrador);
    }

    public Administrador actualizar(String idUsuario, Administrador cambios) {
        return administradorRepository.findById(idUsuario)
                .map(administrador -> {
                    administrador.setCargo(cambios.getCargo());
                    return administradorRepository.save(administrador);
                })
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el administrador con id_usuario " + idUsuario));
    }

    public void eliminar(String idUsuario) {
        if (!administradorRepository.existsById(idUsuario)) {
            throw new RecursoNoEncontradoException("No existe el administrador con id_usuario " + idUsuario);
        }
        administradorRepository.deleteById(idUsuario);
    }
}