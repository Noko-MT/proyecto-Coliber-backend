package com.coliber.coliber_api.repository;

import com.coliber.coliber_api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, String>{
    Optional<Cliente> findByUsuarioIdUsuario(String idUsuario);
}
