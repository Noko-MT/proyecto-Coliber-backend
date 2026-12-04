
package com.coliber.coliber_api.repository;

import com.coliber.coliber_api.model.DetalleCarrito;
import com.coliber.coliber_api.model.DetalleCarritoId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DetalleCarritoRepository extends JpaRepository<DetalleCarrito, DetalleCarritoId> {

    List<DetalleCarrito> findByIdCarrito(Long idCarrito);

    Optional<DetalleCarrito> findByIdCarritoAndIdLibro(Long idCarrito, Long idLibro);

    void deleteByIdCarrito(Long idCarrito);
}