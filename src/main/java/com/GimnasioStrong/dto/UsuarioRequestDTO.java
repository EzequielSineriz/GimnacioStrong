package com.GimnasioStrong.dto;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class UsuarioRequestDTO {
    private String username;
    private String password;
    private String email;
    private String rol;
}
