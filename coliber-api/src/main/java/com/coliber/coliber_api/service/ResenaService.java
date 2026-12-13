
package com.coliber.coliber_api.service;

import com.coliber.coliber_api.model.Resena;
import com.coliber.coliber_api.repository.ResenaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResenaService {

    private final ResenaRepository resenaRepository;

    public ResenaService(ResenaRepository resenaRepository) {
        this.resenaRepository = resenaRepository;
    }

    public List<Resena> listarResenas() {
        return resenaRepository.findAll();
    }

    public List<Resena> buscarPorLibro(Integer idLibro) {
        return resenaRepository.findByIdLibro(idLibro);
    }

    public Resena guardar(Resena resena) {
        if (resena.getCalificacion() == null
                || resena.getCalificacion() < 1
                || resena.getCalificacion() > 5) {
            throw new IllegalArgumentException(
                    "La calificación debe estar entre 1 y 5"
            );
        }

        return resenaRepository.save(resena);
    }

    public void eliminar(Integer idResena) {
        if (!resenaRepository.existsById(idResena)) {
            throw new IllegalArgumentException("La reseña no existe");
        }

        resenaRepository.deleteById(idResena);
    }
}