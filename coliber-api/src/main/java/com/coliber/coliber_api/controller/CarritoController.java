
package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.model.DetalleCarrito;
import com.coliber.coliber_api.service.CarritoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carrito")
@CrossOrigin(origins = "*")
public class CarritoController {

    private final CarritoService carritoService;

    public CarritoController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    @GetMapping
    public ResponseEntity<?> obtenerCarrito(@RequestParam Long idUsuario) {
        try {
            List<DetalleCarrito> detalles = carritoService.obtenerPorUsuario(idUsuario);
            return ResponseEntity.ok(detalles);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> agregarLibro(
            @RequestParam Long idUsuario,
            @RequestParam Long idLibro,
            @RequestParam Integer cantidad) {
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
    public ResponseEntity<?> eliminarCarrito(@RequestParam Long idUsuario) {
        try {
            carritoService.eliminarCarrito(idUsuario);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}