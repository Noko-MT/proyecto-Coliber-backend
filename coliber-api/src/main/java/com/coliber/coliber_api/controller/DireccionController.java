package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.model.Direccion;
import com.coliber.coliber_api.service.DireccionService;
import com.coliber.coliber_api.service.SeguridadService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/direcciones")
public class DireccionController {

    private final DireccionService direccionService;
    private final SeguridadService seguridadService;

    public DireccionController(DireccionService direccionService,
                               SeguridadService seguridadService) {
        this.direccionService = direccionService;
        this.seguridadService = seguridadService;
    }

    private void verificarDuenoDeDireccion(Integer idDireccion) {
        direccionService.buscarPorId(idDireccion)
                .ifPresent(direccion -> seguridadService.verificarPropietario(
                        direccion.getCliente().getIdUsuario()
                ));
    }

    @GetMapping("/cliente/{idUsuario}")
    public ResponseEntity<List<Direccion>> listarPorCliente(@PathVariable String idUsuario) {
        seguridadService.verificarPropietario(idUsuario);
        return ResponseEntity.ok(direccionService.listarPorCliente(idUsuario));
    }

    @GetMapping("/{idDireccion}")
    public ResponseEntity<Direccion> buscarPorId(@PathVariable Integer idDireccion) {
        verificarDuenoDeDireccion(idDireccion);
        return direccionService.buscarPorId(idDireccion)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/cliente/{idUsuario}")
    public ResponseEntity<?> crearDireccion(@PathVariable String idUsuario, @Valid @RequestBody Direccion direccion) {
        seguridadService.verificarPropietario(idUsuario);
        try {
            Direccion creada = direccionService.crearDireccion(idUsuario, direccion);
            return ResponseEntity.status(HttpStatus.CREATED).body(creada);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @PutMapping("/{idDireccion}")
    public ResponseEntity<Direccion> actualizarDireccion(@PathVariable Integer idDireccion, @Valid @RequestBody Direccion direccion) {
        verificarDuenoDeDireccion(idDireccion);
        return direccionService.actualizarDireccion(idDireccion, direccion)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{idDireccion}")
    public ResponseEntity<Void> eliminarDireccion(@PathVariable Integer idDireccion) {
        verificarDuenoDeDireccion(idDireccion);
        if (!direccionService.eliminarDireccion(idDireccion)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
