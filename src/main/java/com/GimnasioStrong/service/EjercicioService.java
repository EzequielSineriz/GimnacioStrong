package com.GimnasioStrong.service;


import com.GimnasioStrong.dto.EjercicioRequestDTO;
import com.GimnasioStrong.dto.EjercicioResponseDTO;
import com.GimnasioStrong.exception.ResourceNotFoundException;
import com.GimnasioStrong.mapper.Mapper;
import com.GimnasioStrong.model.Ejercicio;
import com.GimnasioStrong.model.Rutina;
import com.GimnasioStrong.repository.EjercicioRepository;
import com.GimnasioStrong.repository.RutinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EjercicioService {

    @Autowired
    private EjercicioRepository ejercicioRepository;

    @Autowired
    private RutinaRepository rutinaRepository;

    public EjercicioResponseDTO crear(EjercicioRequestDTO dto) {

        Rutina rutina = rutinaRepository.findById(dto.getRutinaId())
                .orElseThrow(() -> new ResourceNotFoundException("Rutina no encontrada"));

        Ejercicio ejercicio = Mapper.toEntity(dto,rutina);

        ejercicio.setRutina(rutina);

        ejercicioRepository.save(ejercicio);

        return Mapper.toDTO(ejercicio);
    }

    public List<EjercicioResponseDTO> listarPorRutina(Long rutinaId) {
        List<Ejercicio> ejercicios = ejercicioRepository.findAll();
        return ejercicios.stream()
                .map(Mapper::toDTO)
                .toList();
    }
    public EjercicioResponseDTO obtenerPorId(Long id) {
        Ejercicio ejercicio = ejercicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejercicio no encontrado: " + id));
        return Mapper.toDTO(ejercicio);
    }

    public void eliminar(Long id) {
        Ejercicio ejercicio = ejercicioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ejercicio no encontrado"));

        ejercicioRepository.delete(ejercicio);
    }
    public EjercicioResponseDTO actualizarEjercicio(Long id, EjercicioRequestDTO dto) {

        Ejercicio ejercicio = ejercicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejercicio no encontrado: " + id));

        ejercicio.setNombre(dto.getNombre());
        ejercicio.setSeries(dto.getSeries());
        ejercicio.setRepeticiones(dto.getRepeticiones());


        // Actualizar rutina si corresponde
        if (dto.getRutinaId() != null) {
            Rutina rutina = rutinaRepository.findById(dto.getRutinaId())
                    .orElseThrow(() -> new RuntimeException("Rutina no encontrada: " + dto.getRutinaId()));
            ejercicio.setRutina(rutina);
        }

        Ejercicio actualizado = ejercicioRepository.save(ejercicio);
        return Mapper.toDTO(actualizado);
    }

    public List<EjercicioResponseDTO> buscarPorNombre(String nombre) {
        return ejercicioRepository.findByNombreContainingIgnoreCase(nombre)
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    public List<EjercicioResponseDTO> buscarPorRutina(Long rutinaId) {
        return ejercicioRepository.findByRutinaId(rutinaId)
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    public List<EjercicioResponseDTO> obtenerTodos() {
        return ejercicioRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }
}
