package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.exception.RecursoNoEncontradoException;
import com.coliber.coliber_api.model.Administrador;
import com.coliber.coliber_api.service.AdministradorService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/administradores")
public class AdministradorController {

    private final AdministradorService administradorService;

    public AdministradorController(AdministradorService administradorService) {
        this.administradorService = administradorService;
    }

    @GetMapping
    public List<Administrador> listar() {
        return administradorService.listar();
    }

    @GetMapping("/{idUsuario}")
    public Administrador buscarPorId(@PathVariable Long idUsuario) {
        return administradorService.buscarPorId(idUsuario)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Administrador no encontrado con id: " + idUsuario
                ));
    }

    @PostMapping
    public Administrador crear(@RequestBody Administrador administrador) {
        return administradorService.crear(administrador);
    }

    @PutMapping("/{idUsuario}")
    public Administrador actualizar(
            @PathVariable Long idUsuario,
            @RequestBody Administrador cambios) {

        return administradorService.actualizar(idUsuario, cambios);
    }

    @DeleteMapping("/{idUsuario}")
    public void eliminar(@PathVariable Long idUsuario) {
        administradorService.eliminar(idUsuario);
    }
}