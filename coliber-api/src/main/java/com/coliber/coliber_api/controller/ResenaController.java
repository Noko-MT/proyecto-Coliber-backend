
package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.model.Resena;
import com.coliber.coliber_api.service.ResenaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resenas")
@CrossOrigin(origins = "*")
public class ResenaController {

    private final ResenaService resenaService;

    public ResenaController(ResenaService resenaService) {
        this.resenaService = resenaService;
    }

    @GetMapping
    public ResponseEntity<List<Resena>> listarResenas(
            @RequestParam(required = false) Long idLibro) {

        if (idLibro != null) {
            return ResponseEntity.ok(resenaService.buscarPorLibro(idLibro));
        }

        return ResponseEntity.ok(resenaService.listarResenas());
    }

    @PostMapping
    public ResponseEntity<?> crearResena(@Valid @RequestBody Resena resena) {
        try {
            Resena creada = resenaService.guardar(resena);
            return ResponseEntity.status(HttpStatus.CREATED).body(creada);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarResena(@PathVariable Long id) {
        try {
            resenaService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
