package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.model.Cliente;
import com.coliber.coliber_api.service.ClienteService;
import com.coliber.coliber_api.service.SeguridadService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    private final ClienteService clienteService;
    private final SeguridadService seguridadService;

    public ClienteController(ClienteService clienteService,
                             SeguridadService seguridadService) {
        this.clienteService = clienteService;
        this.seguridadService = seguridadService;
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> listarClientes() {
        return ResponseEntity.ok(clienteService.listarClientes());
    }

    @GetMapping("/{idUsuario}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long idUsuario) {
        seguridadService.verificarPropietario(idUsuario);
        return clienteService.buscarPorId(idUsuario)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/usuario/{idUsuario}")
    public ResponseEntity<?> crearClienteParaUsuario(@PathVariable Long idUsuario) {
        seguridadService.verificarPropietario(idUsuario);
        try {
            Cliente creado = clienteService.crearClienteParaUsuario(idUsuario);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
        }
    }
}