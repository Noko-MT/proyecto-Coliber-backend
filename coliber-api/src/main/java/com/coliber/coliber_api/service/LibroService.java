package com.coliber.coliber_api.service;

import java.util.List;

import com.coliber.coliber_api.dto.LibroRequest;
import com.coliber.coliber_api.exception.RecursoNoEncontradoException;
import com.coliber.coliber_api.exception.ReglaDeNegocioException;
import com.coliber.coliber_api.model.Autor;
import com.coliber.coliber_api.model.Libro;
import com.coliber.coliber_api.repository.AutorRepository;
import com.coliber.coliber_api.repository.LibroRepository;
import org.springframework.stereotype.Service;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    public LibroService(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public List<Libro> listar() {
        return libroRepository.findAll();
    }

    public Libro buscarPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el libro con id " + id));
    }

    public Libro crear(LibroRequest request) {
        Autor autor = buscarAutor(request.idAutor());
        return libroRepository.save(request.aEntidad(autor));
    }

    public Libro actualizar(Long id, LibroRequest request) {
        Libro libro = buscarPorId(id);
        libro.setAutor(buscarAutor(request.idAutor()));
        libro.setNombre(request.nombre());
        libro.setDescripcion(request.descripcion());
        libro.setIsbn(request.isbn());
        libro.setEditorial(request.editorial());
        libro.setEdicion(request.edicion());
        libro.setAnio(request.anio());
        libro.setPrecio(request.precio());
        libro.setStock(request.stock());
        libro.setImagen(request.imagen());
        libro.setEstado(request.estado());
        libro.setCategoria(request.categoria());
        return libroRepository.save(libro);
    }

    public void eliminar(Long id) {
        libroRepository.delete(buscarPorId(id));
    }

    private Autor buscarAutor(Long idAutor) {
        if (idAutor == null) {
            throw new ReglaDeNegocioException("El autor del libro es obligatorio");
        }
        return autorRepository.findById(idAutor)
                .orElseThrow(() -> new ReglaDeNegocioException("No existe el autor con id " + idAutor));
    }
}
