package com.GimnasioStrong.service;


import com.GimnasioStrong.dto.SocioRequestDTO;
import com.GimnasioStrong.dto.SocioResponseDTO;
import com.GimnasioStrong.exception.ResourceNotFoundException;
import com.GimnasioStrong.mapper.Mapper;
import com.GimnasioStrong.model.Membresia;
import com.GimnasioStrong.model.Socio;
import com.GimnasioStrong.model.Usuario;
import com.GimnasioStrong.repository.MembresiaRepository;
import com.GimnasioStrong.repository.SocioRepository;
import com.GimnasioStrong.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SocioService {

    @Autowired
    private SocioRepository socioRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private MembresiaRepository membresiaRepository;


    public SocioResponseDTO crear(SocioRequestDTO dto) {

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Membresia membresia = membresiaRepository.findById(dto.getMembresiaId())
                .orElseThrow(() -> new RuntimeException("Membresía no encontrada"));

        // Crear socio base
        Socio socio = Mapper.toEntity(dto);
        socio.setUsuario(usuario);
        socio.setMembresiaActual(membresia);
        socio.setFechaInscripcion(LocalDate.now());
        socio.setActivo(true);

        socioRepository.save(socio);

        return Mapper.toDTO(socio);
    }

    public SocioResponseDTO obtenerPorId(Long id) {

        Socio socio = socioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Socio no encontrado"));

        return Mapper.toDTO(socio);
    }

    public List<SocioResponseDTO> listar() {
        return socioRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    public SocioResponseDTO actualizar(Long id, SocioRequestDTO dto) {

        Socio socio = socioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Socio no encontrado"));

        socio.setNombre(dto.getNombre());
        socio.setApellido(dto.getApellido());
        socio.setDni(dto.getDni());
        socio.setCelular(dto.getCelular());

        if (dto.getUsuarioId() != null) {
            Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                    .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

            socio.setUsuario(usuario);
        }

        if (dto.getMembresiaId() != null) {
            Membresia membresia = membresiaRepository.findById(dto.getMembresiaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Membresía no encontrada"));

            socio.setMembresiaActual(membresia);
        }

        socioRepository.save(socio);

        return Mapper.toDTO(socio);
    }

    public void eliminar(Long id) {
        Socio socio = socioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Socio no encontrado"));

        socioRepository.delete(socio);
    }

    public Optional<Socio> buscarPorDni(String dni) {
        return socioRepository.findByDni(dni);
    }



    public List<Socio> obtenerSociosActivos() {
        return socioRepository.findByActivoTrue();
    }
}
