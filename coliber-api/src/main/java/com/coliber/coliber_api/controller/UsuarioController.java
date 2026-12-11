package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.dto.UsuarioActualizacionRequest;
import com.coliber.coliber_api.dto.UsuarioResponse;
import com.coliber.coliber_api.service.SeguridadService;
import com.coliber.coliber_api.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final SeguridadService seguridadService;

    public UsuarioController(UsuarioService usuarioService,
                             SeguridadService seguridadService) {
        this.usuarioService = usuarioService;
        this.seguridadService = seguridadService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarUsuarios() {
        List<UsuarioResponse> usuarios = usuarioService.listarUsuarios()
                .stream()
                .map(UsuarioResponse::desde)
                .toList();

        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> buscarPorId(@PathVariable Long id) {
        seguridadService.verificarPropietario(id);
        return usuarioService.buscarPorId(id)
                .map(UsuarioResponse::desde)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarUsuario(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioActualizacionRequest datos) {

        seguridadService.verificarPropietario(id);
        try {
            return usuarioService.actualizarUsuario(id, datos)
                    .map(UsuarioResponse::desde)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(409).body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        seguridadService.verificarPropietario(id);
        if (!usuarioService.eliminarUsuario(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}