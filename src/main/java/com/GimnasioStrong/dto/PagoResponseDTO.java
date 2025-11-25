package com.GimnasioStrong.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class PagoResponseDTO {
    private Long id;
    private Double monto;
    private String fechaPago;
    private String metodoPago;
    private String estado;
    private Long socioId;
    private String socioNombre;

}
