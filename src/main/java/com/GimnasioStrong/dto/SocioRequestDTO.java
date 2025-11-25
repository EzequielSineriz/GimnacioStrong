package com.GimnasioStrong.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class SocioRequestDTO {
    private String nombre;
    private String apellido;
    private String dni;
    private String celular;
    private Long usuarioId;
    private Long membresiaId;
}
