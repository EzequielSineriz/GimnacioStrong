package com.GimnasioStrong.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Builder
@Getter @Setter
public class EjercicioResponseDTO {
    private Long id;
    private String nombre;
    private Integer series;
    private Integer repeticiones;

}
