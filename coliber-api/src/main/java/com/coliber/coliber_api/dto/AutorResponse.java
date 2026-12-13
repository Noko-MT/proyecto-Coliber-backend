package com.coliber.coliber_api.dto;

import java.time.LocalDate;

import com.coliber.coliber_api.model.Autor;

public record AutorResponse(
        Integer id,
        String nombre,
        String biografia,
        LocalDate fechaNacimiento
) {
    public static AutorResponse desde(Autor autor) {
        return new AutorResponse(
                autor.getId(),
                autor.getNombre(),
                autor.getBiografia(),
                autor.getFechaNacimiento()
        );
    }
}