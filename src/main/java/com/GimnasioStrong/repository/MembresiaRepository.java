package com.GimnasioStrong.repository;

import com.GimnasioStrong.model.Membresia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MembresiaRepository extends JpaRepository<Membresia, Long> {

    // Obtener membresías activas
    List<Membresia> findByActivoTrue();



    // Buscar por tipo (mensual, trimestral, anual)
    List<Membresia> findByTipo(String tipo);
}
