package com.GimnasioStrong.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter @Setter
public class MembresiaRequestDTO {
    private String tipo;
    private Double precio;
    private Boolean activo;
    private Integer duracionDias;


}
