package com.coliber.coliber_api.repository;

import com.coliber.coliber_api.model.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DireccionRepository extends JpaRepository<Direccion, Integer>{
    List<Direccion> findByClienteIdUsuario(String idUsuario);
}
