package com.GimnasioStrong.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class SocioResponseDTO {
    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String celular;
    private Boolean activo;
    private String fechaInscripcion;

    private Long membresiaId;

    private Long usuarioId;

}
