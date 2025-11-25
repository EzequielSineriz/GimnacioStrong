package com.GimnasioStrong.dto;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter @Setter
public class EntrenadorRequestDTO {
    private String nombre;
    private String especialidad;
    private Long usuarioId;
}
