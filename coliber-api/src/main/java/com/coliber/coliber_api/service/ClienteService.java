package com.coliber.coliber_api.service;

import com.coliber.coliber_api.model.Cliente;
import com.coliber.coliber_api.model.Usuario;
import com.coliber.coliber_api.repository.ClienteRepository;
import com.coliber.coliber_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;

    public ClienteService(ClienteRepository clienteRepository, UsuarioRepository usuarioRepository) {
        this.clienteRepository = clienteRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> buscarPorId(String idUsuario) {
        return clienteRepository.findById(idUsuario);
    }

    public Cliente crearClienteParaUsuario(String idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("No existe un usuario con el id: " + idUsuario));

        if (clienteRepository.existsById(idUsuario)) {
            throw new IllegalArgumentException("Ese usuario ya está registrado como cliente");
        }

        Cliente cliente = new Cliente();
        cliente.setUsuario(usuario);
        return clienteRepository.save(cliente);
    }
}
