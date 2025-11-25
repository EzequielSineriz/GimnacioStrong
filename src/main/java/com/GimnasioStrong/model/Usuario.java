package com.GimnasioStrong.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Rol rol;

    @Column(nullable = false, unique = true)
    private String email;

    // Un usuario puede ser asociado a un socio o entrenador (opcional)
    @OneToOne(mappedBy = "usuario")
    private Socio socio;

    //@OneToOne(mappedBy = "usuario")
    //private Entrenador entrenador;
}
