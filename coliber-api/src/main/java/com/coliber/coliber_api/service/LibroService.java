package com.coliber.coliber_api.service;

import java.util.List;

import com.coliber.coliber_api.dto.LibroRequest;
import com.coliber.coliber_api.exception.RecursoNoEncontradoException;
import com.coliber.coliber_api.exception.ReglaDeNegocioException;
import com.coliber.coliber_api.model.Autor;
import com.coliber.coliber_api.model.Administrador;
import com.coliber.coliber_api.model.Libro;
import com.coliber.coliber_api.repository.AutorRepository;
import com.coliber.coliber_api.repository.AdministradorRepository;
import com.coliber.coliber_api.repository.LibroRepository;
import org.springframework.stereotype.Service;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;
    private final AdministradorRepository administradorRepository;
    private final SeguridadService seguridadService;

    public LibroService(LibroRepository libroRepository, AutorRepository autorRepository,
                        AdministradorRepository administradorRepository,
                        SeguridadService seguridadService) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
        this.administradorRepository = administradorRepository;
        this.seguridadService = seguridadService;
    }

    public List<Libro> listar() {
        return libroRepository.findAll();
    }

    public Libro buscarPorId(Integer id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el libro con id " + id));
    }

    public Libro crear(LibroRequest request) {
        Autor autor = buscarAutor(request.idAutor());
        Administrador administrador = buscarAdministrador(seguridadService.obtenerIdUsuarioActual());
        return libroRepository.save(request.aEntidad(autor, administrador));
    }

    public Libro actualizar(Integer id, LibroRequest request) {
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

    public void eliminar(Integer id) {
        libroRepository.delete(buscarPorId(id));
    }

    private Autor buscarAutor(Integer idAutor) {
        if (idAutor == null) {
            throw new ReglaDeNegocioException("El autor del libro es obligatorio");
        }
        return autorRepository.findById(idAutor)
                .orElseThrow(() -> new ReglaDeNegocioException("No existe el autor con id " + idAutor));
    }

    private Administrador buscarAdministrador(String idAdministrador) {
        return administradorRepository.findById(idAdministrador)
                .orElseThrow(() -> new ReglaDeNegocioException(
                        "No existe el administrador con id " + idAdministrador));
    }
}
