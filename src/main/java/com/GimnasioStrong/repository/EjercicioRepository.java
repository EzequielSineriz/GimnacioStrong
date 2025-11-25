package com.GimnasioStrong.repository;

import com.GimnasioStrong.model.Ejercicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
@Repository
public interface EjercicioRepository extends JpaRepository<Ejercicio, Long> {
    // Buscar ejercicios por nombre (contiene)
    List<Ejercicio> findByNombreContainingIgnoreCase(String nombre);


    List<Ejercicio> findByRutinaId(Long rutinaId);
}
