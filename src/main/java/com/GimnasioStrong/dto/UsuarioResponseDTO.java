package com.GimnasioStrong.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class UsuarioResponseDTO {
    private Long id;
    private String username;
    private String email;
    private String rol;
}
