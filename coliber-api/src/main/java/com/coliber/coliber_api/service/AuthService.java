
package com.coliber.coliber_api.service;

import com.coliber.coliber_api.dto.LoginRequest;
import com.coliber.coliber_api.dto.RegistroRequest;
import com.coliber.coliber_api.model.Cliente;
import com.coliber.coliber_api.model.RolUsuario;
import com.coliber.coliber_api.model.Usuario;
import com.coliber.coliber_api.repository.ClienteRepository;
import com.coliber.coliber_api.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(
            UsuarioRepository usuarioRepository,
            ClienteRepository clienteRepository) {

        this.usuarioRepository = usuarioRepository;
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Transactional
    public Usuario registrar(RegistroRequest datos) {

        if (usuarioRepository.existsByCorreo(datos.correo())) {
            throw new IllegalArgumentException(
                    "Ya existe un usuario con ese correo"
            );
        }

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(UUID.randomUUID().toString());
        usuario.setNombre(datos.nombre());
        usuario.setCorreo(datos.correo());
        usuario.setContrasena(
                passwordEncoder.encode(datos.contrasena())
        );
        usuario.setRol(RolUsuario.CLIENTE);

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        Cliente cliente = new Cliente();
        cliente.setUsuario(usuarioGuardado);
        clienteRepository.save(cliente);

        return usuarioGuardado;
    }

    @Transactional(readOnly = true)
    public Usuario iniciarSesion(LoginRequest datos) {

        Usuario usuario = usuarioRepository.findByCorreo(datos.correo())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Correo o contraseña incorrectos"
                ));

        if (usuario.getContrasena() == null
                || !passwordEncoder.matches(datos.contrasena(), usuario.getContrasena())) {

            throw new IllegalArgumentException(
                    "Correo o contraseña incorrectos"
            );
        }

        return usuario;
    }
}