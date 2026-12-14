
package com.coliber.coliber_api.repository;

import com.coliber.coliber_api.model.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CarritoRepository extends JpaRepository<Carrito, Integer> {

    Optional<Carrito> findByClienteIdUsuario(String idUsuario);
}