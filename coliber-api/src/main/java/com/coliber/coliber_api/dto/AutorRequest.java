package com.coliber.coliber_api.dto;

import java.time.LocalDate;

import com.coliber.coliber_api.model.Autor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AutorRequest(
        @NotBlank(message = "El nombre del autor es obligatorio")
        @Size(max = 200, message = "El nombre no puede superar 200 caracteres")
        String nombre,
        String biografia,
        LocalDate fechaNacimiento
) {
    public Autor aEntidad() {
        Autor autor = new Autor();
        autor.setNombre(nombre);
        autor.setBiografia(biografia);
        autor.setFechaNacimiento(fechaNacimiento);
        return autor;
    }
}