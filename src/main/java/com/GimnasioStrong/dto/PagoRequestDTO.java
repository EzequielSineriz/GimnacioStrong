package com.GimnasioStrong.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class PagoRequestDTO {
    private Double monto;
    private String fechaPago;
    private String metodoPago;
    private String estado;
    private Long socioId;
}
