package com.GimnasioStrong.service;


import com.GimnasioStrong.dto.PagoRequestDTO;
import com.GimnasioStrong.dto.PagoResponseDTO;
import com.GimnasioStrong.exception.ResourceNotFoundException;
import com.GimnasioStrong.mapper.Mapper;
import com.GimnasioStrong.model.MetodoPago;
import com.GimnasioStrong.model.Pago;
import com.GimnasioStrong.model.Socio;
import com.GimnasioStrong.repository.PagoRepository;
import com.GimnasioStrong.repository.SocioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private SocioRepository socioRepository;


    public PagoResponseDTO crearPago(PagoRequestDTO dto) {

        Socio socio = socioRepository.findById(dto.getSocioId())
                .orElseThrow(() -> new RuntimeException("Socio no encontrado"));

        Pago pago = Mapper.toEntity(dto, socio);

        pagoRepository.save(pago);

        return Mapper.toDTO(pago);
    }

    public PagoResponseDTO obtenerPorId(Long id) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado"));

        return Mapper.toDTO(pago);
    }

    public List<PagoResponseDTO> listar() {
        return pagoRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    public void eliminar(Long id) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado"));

        pagoRepository.delete(pago);
    }


    public List<PagoResponseDTO> obtenerPagosPorSocio(Long socioId) {
        return pagoRepository.findBySocioId(socioId)
                .stream().map(Mapper::toDTO)
                .toList();
    }


    public List<PagoResponseDTO> obtenerPagosPorMetodo(String metodo) {
        MetodoPago mp = MetodoPago.valueOf(metodo.toUpperCase());

        return pagoRepository.findByMetodoPago(mp)
                .stream().map(Mapper::toDTO)
                .toList();
    }

    public List<PagoResponseDTO> obtenerPagosEntreFechas(LocalDate desde, LocalDate hasta) {
        return pagoRepository.findByFechaPagoBetween(desde, hasta)
                .stream().map(Mapper::toDTO)
                .toList();
    }


}
