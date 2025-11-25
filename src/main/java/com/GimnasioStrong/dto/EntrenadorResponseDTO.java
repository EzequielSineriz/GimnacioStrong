package com.GimnasioStrong.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class EntrenadorResponseDTO {
    private Long id;
    private String nombre;
    private String especialidad;
    private Long usuarioId;

}
