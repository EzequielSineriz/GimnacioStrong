package com.GimnasioStrong.repository;

import com.GimnasioStrong.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Para autenticación con JWT
   // Optional<Usuario> findByUsername(String username);

    //boolean existsByUsername(String username);
}
