package com.GimnasioStrong.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class MembresiaResponseDTO {
    private Long id;
    private String tipo;
    private Double precio;
    private Boolean activo;
    private Integer duracionDias;

}
