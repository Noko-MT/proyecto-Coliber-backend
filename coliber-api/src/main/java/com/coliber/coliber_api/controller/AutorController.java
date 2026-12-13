package com.coliber.coliber_api.controller;

import java.util.List;

import com.coliber.coliber_api.dto.AutorRequest;
import com.coliber.coliber_api.dto.AutorResponse;
import com.coliber.coliber_api.service.AutorService;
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
@RequestMapping("/api/autores")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    public List<AutorResponse> listar() {
        return autorService.listar().stream().map(AutorResponse::desde).toList();
    }

    @GetMapping("/{id}")
    public AutorResponse buscarPorId(@PathVariable Integer id) {
        return AutorResponse.desde(autorService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<AutorResponse> crear(@Valid @RequestBody AutorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(AutorResponse.desde(autorService.crear(request)));
    }

    @PutMapping("/{id}")
    public AutorResponse actualizar(@PathVariable Integer id, @Valid @RequestBody AutorRequest request) {
        return AutorResponse.desde(autorService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        autorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

