package com.GimnasioStrong.model;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Builder
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ejercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Integer series;
    private Integer repeticiones;

    @ManyToOne
    @JoinColumn(name = "rutina_id")
    private Rutina rutina;
}
