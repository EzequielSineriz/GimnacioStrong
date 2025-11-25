package com.GimnasioStrong.repository;


import com.GimnasioStrong.model.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {

    // Buscar por especialidad (funcional, musculación, crossfit, etc.)
    List<Entrenador> findByEspecialidadContainingIgnoreCase(String especialidad);


}
