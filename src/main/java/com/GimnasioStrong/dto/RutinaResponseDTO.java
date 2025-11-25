package com.GimnasioStrong.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
@Builder
public class RutinaResponseDTO {
    private Long id;
    private String titulo;
    private String descripcion;

    private Long socioId;
    private String socioNombre;
    private Long entrenadorId;
    private String entrenadorNombre;


    private List<EjercicioResponseDTO> ejercicios;
}
