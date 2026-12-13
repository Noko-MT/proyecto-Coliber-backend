package com.coliber.coliber_api.service;

import java.util.List;

import com.coliber.coliber_api.dto.AutorRequest;
import com.coliber.coliber_api.exception.RecursoNoEncontradoException;
import com.coliber.coliber_api.model.Autor;
import com.coliber.coliber_api.repository.AutorRepository;
import org.springframework.stereotype.Service;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public List<Autor> listar() {
        return autorRepository.findAll();
    }

    public Autor buscarPorId(Integer id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el autor con id " + id));
    }

    public Autor crear(AutorRequest request) {
        return autorRepository.save(request.aEntidad());
    }

    public Autor actualizar(Integer id, AutorRequest request) {
        Autor autor = buscarPorId(id);
        autor.setNombre(request.nombre());
        autor.setBiografia(request.biografia());
        autor.setFechaNacimiento(request.fechaNacimiento());
        return autorRepository.save(autor);
    }

    public void eliminar(Integer id) {
        autorRepository.delete(buscarPorId(id));
    }
}
