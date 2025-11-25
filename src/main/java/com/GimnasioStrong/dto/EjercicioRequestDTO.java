package com.GimnasioStrong.dto;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class EjercicioRequestDTO {
    private String nombre;
    private Integer series;
    private Integer repeticiones;
    private Double peso;
    private Long rutinaId;
}
