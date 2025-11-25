package com.GimnasioStrong.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;


@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Socio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;
    private String dni;
    private String celular;

    private Boolean activo = true;

    private LocalDate fechaInscripcion;

    // Relación con Usuario
    @OneToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "membresia_id")
    private Membresia membresiaActual;

    // Relación con Pagos
    @OneToMany(mappedBy = "socio", cascade = CascadeType.ALL)
    private List<Pago> pagos;

    // Relación con Rutina
    @OneToMany(mappedBy = "socio", cascade = CascadeType.ALL)
    private List<Rutina> rutinas;
}
