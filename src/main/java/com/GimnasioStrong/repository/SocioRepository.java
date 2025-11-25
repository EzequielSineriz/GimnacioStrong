package com.GimnasioStrong.repository;

import com.GimnasioStrong.model.Socio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SocioRepository extends JpaRepository<Socio, Long> {
    // Buscar socio por DNI
    Optional<Socio> findByDni(String dni);


    // Buscar socios activos
    List<Socio> findByActivoTrue();
}
