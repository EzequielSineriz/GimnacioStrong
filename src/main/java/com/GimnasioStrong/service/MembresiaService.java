package com.GimnasioStrong.service;


import com.GimnasioStrong.dto.MembresiaRequestDTO;
import com.GimnasioStrong.dto.MembresiaResponseDTO;
import com.GimnasioStrong.exception.ResourceNotFoundException;
import com.GimnasioStrong.mapper.Mapper;
import com.GimnasioStrong.model.Membresia;
import com.GimnasioStrong.model.Socio;
import com.GimnasioStrong.model.TipoMembresia;
import com.GimnasioStrong.repository.MembresiaRepository;
import com.GimnasioStrong.repository.SocioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembresiaService {

    @Autowired
    private MembresiaRepository membresiaRepository;

    @Autowired
    private SocioRepository socioRepository;


    public MembresiaResponseDTO crear(MembresiaRequestDTO dto) {

        Membresia membresia = Mapper.toEntity(dto);
        membresia = membresiaRepository.save(membresia);

        return Mapper.toDTO(membresia);
    }

    public MembresiaResponseDTO obtenerPorId(Long id) {
        Membresia membresia = membresiaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membresía no encontrada"));

        return Mapper.toDTO(membresia);
    }

    public List<MembresiaResponseDTO> listar() {
        return membresiaRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    public MembresiaResponseDTO actualizar(Long id, MembresiaRequestDTO dto) {

        Membresia m = membresiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Membresía no encontrada"));


        m.setTipo(dto.getTipo());
        m.setPrecio(dto.getPrecio());
        m.setActivo(dto.getActivo());
        m.setDuracionDias(dto.getDuracionDias());

        membresiaRepository.save(m);

        return Mapper.toDTO(m);
    }

    public void eliminar(Long id) {
        Membresia membresia = membresiaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membresía no encontrada"));

        membresiaRepository.delete(membresia);
    }

    public List<MembresiaResponseDTO> obtenerActivas() {
        return membresiaRepository.findByActivoTrue()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }



    public List<MembresiaResponseDTO> obtenerPorTipo(String tipo) {
        return membresiaRepository.findByTipo(tipo)
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }
}
