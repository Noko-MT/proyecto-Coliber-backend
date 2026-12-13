package com.coliber.coliber_api.dto;

import java.math.BigDecimal;

import com.coliber.coliber_api.model.Libro;

public record LibroResponse(
        Integer id,
        String nombre,
        Integer idAutor,
        String idAdministrador,
        String autor,
        String descripcion,
        String isbn,
        String editorial,
        String edicion,
        Integer anio,
        BigDecimal precio,
        int stock,
        String imagen,
        String estado,
        String categoria
) {
    public static LibroResponse desde(Libro libro) {
        return new LibroResponse(
                libro.getId(),
                libro.getNombre(),
                libro.getAutor().getId(),
                libro.getAdministrador().getIdUsuario(),
                libro.getAutor().getNombre(),
                libro.getDescripcion(),
                libro.getIsbn(),
                libro.getEditorial(),
                libro.getEdicion(),
                libro.getAnio(),
                libro.getPrecio(),
                libro.getStock(),
                libro.getImagen(),
                libro.getEstado(),
                libro.getCategoria()
        );
    }
}

