package com.coliber.coliber_api.controller;

import java.util.List;

import com.coliber.coliber_api.dto.LibroRequest;
import com.coliber.coliber_api.dto.LibroResponse;
import com.coliber.coliber_api.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping
    public List<LibroResponse> listar() {
        return libroService.listar().stream().map(LibroResponse::desde).toList();
    }

    @GetMapping("/{id}")
    public LibroResponse buscarPorId(@PathVariable Integer id) {
        return LibroResponse.desde(libroService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<LibroResponse> crear(@Valid @RequestBody LibroRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(LibroResponse.desde(libroService.crear(request)));
    }

    @PutMapping("/{id}")
    public LibroResponse actualizar(@PathVariable Integer id, @Valid @RequestBody LibroRequest request) {
        return LibroResponse.desde(libroService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}