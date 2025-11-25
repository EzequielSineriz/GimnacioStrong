package com.GimnasioStrong.dto;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
@Builder
public class RutinaRequestDTO {
    private String titulo;
    private String descripcion;
    private Long socioId;
    private Long entrenadorId;
    private List<EjercicioRequestDTO> ejercicios;
}
