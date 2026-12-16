package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.model.DetalleCarrito;
import com.coliber.coliber_api.service.CarritoService;
import com.coliber.coliber_api.service.SeguridadService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carrito")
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
    public ResponseEntity<?> obtenerCarrito(@RequestParam @NotBlank String idUsuario) {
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
            @RequestParam @NotBlank String idUsuario,
            @RequestParam @Positive Integer idLibro,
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

    @PutMapping
    public ResponseEntity<?> actualizarCantidad(
            @RequestParam @NotBlank String idUsuario,
            @RequestParam @Positive Integer idLibro,
            @RequestParam @Positive Integer cantidad) {
        seguridadService.verificarPropietario(idUsuario);
        try {
            return ResponseEntity.ok(
                    carritoService.actualizarCantidad(idUsuario, idLibro, cantidad)
            );
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @DeleteMapping(params = {"idUsuario", "idLibro"})
    public ResponseEntity<?> eliminarLibro(
            @RequestParam @NotBlank String idUsuario,
            @RequestParam @Positive Integer idLibro) {
        seguridadService.verificarPropietario(idUsuario);
        try {
            carritoService.eliminarLibro(idUsuario, idLibro);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @DeleteMapping
    public ResponseEntity<?> eliminarCarrito(@RequestParam @NotBlank String idUsuario) {
        seguridadService.verificarPropietario(idUsuario);
        try {
            carritoService.eliminarCarrito(idUsuario);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
