package com.coliber.coliber_api.repository;

import com.coliber.coliber_api.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro, Integer> {
}
