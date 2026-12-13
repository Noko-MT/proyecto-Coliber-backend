package com.coliber.coliber_api.dto;

import java.math.BigDecimal;

import com.coliber.coliber_api.model.Autor;
import com.coliber.coliber_api.model.Administrador;
import com.coliber.coliber_api.model.Libro;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record LibroRequest(
        @NotNull(message = "El autor es obligatorio")
        @Positive(message = "El id del autor debe ser positivo")
        Integer idAutor,

        @NotBlank(message = "El nombre del libro es obligatorio")
        @Size(max = 200, message = "El nombre no puede superar 200 caracteres")
        String nombre,

        String descripcion,
        @Size(max = 20, message = "El ISBN no puede superar 20 caracteres")
        String isbn,
        @Size(max = 100, message = "La editorial no puede superar 100 caracteres")
        String editorial,
        @Size(max = 50, message = "La edición no puede superar 50 caracteres")
        String edicion,
        @Min(value = 1, message = "El año debe ser positivo")
        Integer anio,

        @NotNull(message = "El precio es obligatorio")
        @PositiveOrZero(message = "El precio no puede ser negativo")
        @Digits(integer = 8, fraction = 2, message = "El precio admite hasta 8 enteros y 2 decimales")
        BigDecimal precio,

        @NotNull(message = "El stock es obligatorio")
        @Min(value = 0, message = "El stock no puede ser negativo")
        Integer stock,

        @Size(max = 255, message = "La imagen no puede superar 255 caracteres")
        String imagen,
        @Size(max = 30, message = "El estado no puede superar 30 caracteres")
        String estado,
        @Size(max = 80, message = "La categoría no puede superar 80 caracteres")
        String categoria
) {
    public Libro aEntidad(
            Autor autor,
            Administrador administrador) {
        Libro libro = new Libro();
        libro.setAutor(autor);
        libro.setAdministrador(administrador);
        libro.setNombre(nombre);
        libro.setDescripcion(descripcion);
        libro.setIsbn(isbn);
        libro.setEditorial(editorial);
        libro.setEdicion(edicion);
        libro.setAnio(anio);
        libro.setPrecio(precio);
        libro.setStock(stock);
        libro.setImagen(imagen);
        libro.setEstado(estado);
        libro.setCategoria(categoria);
        return libro;
    }
}
