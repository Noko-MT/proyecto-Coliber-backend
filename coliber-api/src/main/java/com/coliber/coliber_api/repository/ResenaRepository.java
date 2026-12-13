
package com.coliber.coliber_api.repository;

import com.coliber.coliber_api.model.Resena;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResenaRepository extends JpaRepository<Resena, Integer> {

    List<Resena> findByIdLibro(Integer idLibro);

    List<Resena> findByIdUsuario(String idUsuario);
}