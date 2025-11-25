package com.GimnasioStrong.service;

import com.GimnasioStrong.dto.RutinaRequestDTO;
import com.GimnasioStrong.dto.RutinaResponseDTO;
import com.GimnasioStrong.exception.ResourceNotFoundException;
import com.GimnasioStrong.mapper.Mapper;
import com.GimnasioStrong.model.Entrenador;
import com.GimnasioStrong.model.Rutina;
import com.GimnasioStrong.model.Socio;
import com.GimnasioStrong.repository.EntrenadorRepository;
import com.GimnasioStrong.repository.RutinaRepository;
import com.GimnasioStrong.repository.SocioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RutinaService {

    @Autowired
    private SocioRepository socioRepository;

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    @Autowired
    private RutinaRepository rutinaRepository;

    public  RutinaResponseDTO crear(RutinaRequestDTO dto) {

        Socio socio = socioRepository.findById(dto.getSocioId())
                .orElseThrow(() -> new ResourceNotFoundException("Socio no encontrado"));

        Entrenador entrenador = entrenadorRepository.findById(dto.getEntrenadorId())
                .orElseThrow(() -> new ResourceNotFoundException("Entrenador no encontrado"));

        Rutina rutina = Mapper.toEntity(dto, socio, entrenador);

        rutina.setSocio(socio);
        rutina.setEntrenador(entrenador);
        rutina.setEjercicios(new ArrayList<>());

        rutinaRepository.save(rutina);

        return Mapper.toDTO(rutina);
    }

    public RutinaResponseDTO obtenerPorId(Long id) {
        Rutina rutina = rutinaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rutina no encontrada"));

        return Mapper.toDTO(rutina);
    }

    public List<RutinaResponseDTO> listar() {
        return rutinaRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    public void eliminar(Long id) {
        Rutina rutina = rutinaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rutina no encontrada"));

        rutinaRepository.delete(rutina);
    }



    public List<RutinaResponseDTO> obtenerPorSocio(Long socioId) {
        return rutinaRepository.findBySocioId(socioId)
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }


    public List<RutinaResponseDTO> obtenerPorEntrenador(Long entrenadorId) {
        return rutinaRepository.findByEntrenadorId(entrenadorId)
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }
}
