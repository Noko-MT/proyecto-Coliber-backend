package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.model.DetalleCarrito;
import com.coliber.coliber_api.service.CarritoService;
import com.coliber.coliber_api.service.SeguridadService;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carrito")
@CrossOrigin(origins = "*")
@Validated
public class CarritoController {

    private final CarritoService carritoService;
    private final SeguridadService seguridadService;

    public CarritoController(CarritoService carritoService,
                             SeguridadService seguridadService) {
        this.carritoService = carritoService;
        this.seguridadService = seguridadService;
    }

    @GetMapping
    public ResponseEntity<?> obtenerCarrito(@RequestParam @Positive Long idUsuario) {
        seguridadService.verificarPropietario(idUsuario);
        try {
            List<DetalleCarrito> detalles = carritoService.obtenerPorUsuario(idUsuario);
            return ResponseEntity.ok(detalles);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> agregarLibro(
            @RequestParam @Positive Long idUsuario,
            @RequestParam @Positive Long idLibro,
            @RequestParam @Positive Integer cantidad) {
        seguridadService.verificarPropietario(idUsuario);
        try {
            DetalleCarrito detalle = carritoService.agregarLibro(
                    idUsuario, idLibro, cantidad
            );
            return ResponseEntity.ok(detalle);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @DeleteMapping
    public ResponseEntity<?> eliminarCarrito(@RequestParam @Positive Long idUsuario) {
        seguridadService.verificarPropietario(idUsuario);
        try {
            carritoService.eliminarCarrito(idUsuario);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
