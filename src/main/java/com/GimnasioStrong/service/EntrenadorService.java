package com.GimnasioStrong.service;

import com.GimnasioStrong.dto.EntrenadorRequestDTO;
import com.GimnasioStrong.dto.EntrenadorResponseDTO;
import com.GimnasioStrong.exception.ResourceNotFoundException;
import com.GimnasioStrong.mapper.Mapper;
import com.GimnasioStrong.model.Entrenador;
import com.GimnasioStrong.model.Usuario;
import com.GimnasioStrong.repository.EntrenadorRepository;
import com.GimnasioStrong.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntrenadorService {

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public EntrenadorResponseDTO crear(EntrenadorRequestDTO dto) {

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        Entrenador entrenador = Mapper.toEntity(dto);

        entrenador.setUsuario(usuario);

        entrenadorRepository.save(entrenador);

        return Mapper.toDTO(entrenador);
    }

    public EntrenadorResponseDTO obtenerPorId(Long id) {

        Entrenador entrenador = entrenadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entrenador no encontrado"));

        return Mapper.toDTO(entrenador);
    }

    public List<EntrenadorResponseDTO> listar() {
        return entrenadorRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    public EntrenadorResponseDTO actualizar(Long id, EntrenadorRequestDTO dto) {

        Entrenador entrenador = entrenadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entrenador no encontrado"));

        entrenador.setNombre(dto.getNombre());
        entrenador.setEspecialidad(dto.getEspecialidad());

        if (dto.getUsuarioId() != null) {
            Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                    .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
            entrenador.setUsuario(usuario);
        }

        entrenadorRepository.save(entrenador);

        return Mapper.toDTO(entrenador);
    }

    public void eliminar(Long id) {
        Entrenador entrenador = entrenadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entrenador no encontrado"));

        entrenadorRepository.delete(entrenador);
    }

    public List<EntrenadorResponseDTO> buscarPorEspecialidad(String especialidad) {
        return entrenadorRepository.findByEspecialidadContainingIgnoreCase(especialidad)
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

}
