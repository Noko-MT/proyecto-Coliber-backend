
package com.coliber.coliber_api.repository;

import com.coliber.coliber_api.model.Resena;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResenaRepository extends JpaRepository<Resena, Long> {

    List<Resena> findByIdLibro(Long idLibro);

    List<Resena> findByIdUsuario(Long idUsuario);
}