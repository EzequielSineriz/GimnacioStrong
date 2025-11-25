package com.GimnasioStrong.repository;

import com.GimnasioStrong.model.Rutina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RutinaRepository extends JpaRepository<Rutina, Long> {


    // Rutinas asignadas a un socio
    List<Rutina> findBySocioId(Long socioId);

    // Rutinas asignadas a un entrenador
    List<Rutina> findByEntrenadorId(Long entrenadorId);


}
