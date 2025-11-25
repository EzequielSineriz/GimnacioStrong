package com.GimnasioStrong.mapper;

import com.GimnasioStrong.dto.*;
import com.GimnasioStrong.model.*;

import java.time.LocalDate;
import java.util.List;

public class Mapper {

    public static EjercicioResponseDTO toDTO(Ejercicio ejercicio){
        if (ejercicio == null) return null;
        return EjercicioResponseDTO.builder()
                .id(ejercicio.getId())
                .nombre(ejercicio.getNombre())
                .series(ejercicio.getSeries())
                .repeticiones(ejercicio.getRepeticiones())
                .build();
    }

    public static EntrenadorResponseDTO toDTO(Entrenador entrenador){
        if(entrenador == null) return null;
        return EntrenadorResponseDTO.builder()
                .id(entrenador.getId())
                .nombre(entrenador.getNombre())
                .especialidad(entrenador.getEspecialidad())
                .usuarioId(entrenador.getUsuario().getId())
                .build();
    }



    public static PagoResponseDTO toDTO(Pago pago) {
        return PagoResponseDTO.builder()
                .id(pago.getId())
                .monto(pago.getMonto())
                .fechaPago(String.valueOf(pago.getFechaPago()))
                .metodoPago(pago.getMetodoPago().name())
                .estado(pago.getEstado().name())
                .socioId(pago.getSocio().getId())
                .socioNombre(
                        pago.getSocio().getNombre() + " " + pago.getSocio().getApellido()
                )
                .build();
    }

    public static RutinaResponseDTO toDTO(Rutina rutina) {
        return RutinaResponseDTO.builder()
                .id(rutina.getId())
                .titulo(rutina.getTitulo())
                .descripcion(rutina.getDescripcion())

                .socioId(rutina.getSocio() != null ? rutina.getSocio().getId() : null)
                .socioNombre(rutina.getSocio() != null ? rutina.getSocio().getNombre() : null)

                .entrenadorId(rutina.getEntrenador() != null ? rutina.getEntrenador().getId() : null)
                .entrenadorNombre(rutina.getEntrenador() != null ? rutina.getEntrenador().getNombre() : null)

                .ejercicios(
                        rutina.getEjercicios().stream()
                                .map(Mapper::toDTO)
                                .toList()
                )
                .build();
    }


    public static SocioResponseDTO toDTO(Socio socio) {
        if (socio == null) return null;

        return SocioResponseDTO.builder()
                .id(socio.getId())
                .nombre(socio.getNombre())
                .apellido(socio.getApellido())
                .dni(socio.getDni())
                .celular(socio.getCelular())
                .activo(socio.getActivo())
                .fechaInscripcion(
                        socio.getFechaInscripcion() != null
                                ? socio.getFechaInscripcion().toString()
                                : null
                )
                .usuarioId(
                        socio.getUsuario() != null
                                ? socio.getUsuario().getId()
                                : null
                )
                .membresiaId(
                        socio.getMembresiaActual() != null
                                ? socio.getMembresiaActual().getId()
                                : null
                )
                .build();
    }

    public static UsuarioResponseDTO toDTO(Usuario usuario){
        if(usuario == null)return null;

        return UsuarioResponseDTO.builder()
                .id(usuario.getId())
                .username(usuario.getUsername())
                .email(usuario.getEmail())
                .rol(usuario.getRol().toString())
                .build();
    }

    public static Ejercicio toEntity(EjercicioRequestDTO dto, Rutina rutina){
        if(dto == null)return null;

        return Ejercicio.builder()
                .id(null)
                .nombre(dto.getNombre())
                .series(dto.getSeries())
                .repeticiones(dto.getRepeticiones())
                .rutina(rutina)
                .build();

        }

    public static Entrenador toEntity(EntrenadorRequestDTO dto){
        if(dto == null) return null;

        Usuario usuario = null;
        if(dto.getUsuarioId()!= null){
            usuario = Usuario.builder()
                    .id(dto.getUsuarioId())
                    .build();
        }
        return Entrenador.builder()
                .nombre(dto.getNombre())
                .especialidad(dto.getEspecialidad())
                .usuario(usuario)
                .build();
    }
    public static Membresia toEntity(MembresiaRequestDTO dto) {
        return Membresia.builder()
                .tipo(dto.getTipo())
                .precio(dto.getPrecio())
                .activo(dto.getActivo())
                .duracionDias(dto.getDuracionDias())

                .build();
    }

    public static MembresiaResponseDTO toDTO(Membresia m) {
        return MembresiaResponseDTO.builder()
                .id(m.getId())
                .tipo(m.getTipo())
                .precio(m.getPrecio())
                .activo(m.getActivo())
                .duracionDias(m.getDuracionDias())
                .build();
    }

    public static Pago toEntity(PagoRequestDTO dto, Socio socio) {
        return Pago.builder()
                .monto(dto.getMonto())
                .fechaPago(LocalDate.parse(dto.getFechaPago()))
                .metodoPago(MetodoPago.valueOf(dto.getMetodoPago().toUpperCase()))
                .estado(EstadoPago.valueOf(dto.getEstado().toUpperCase()))
                .socio(socio)
                .build();
    }


    public static Rutina toEntity(RutinaRequestDTO dto, Socio socio, Entrenador entrenador) {

        Rutina rutina = Rutina.builder()
                .titulo(dto.getTitulo())
                .descripcion(dto.getDescripcion())
                .socio(socio)
                .entrenador(entrenador)
                .build();

        // Asignar ejercicios a la rutina
        if(dto.getEjercicios() != null) {
            List<Ejercicio> listaEj = dto.getEjercicios().stream()
                    .map(e -> Mapper.toEntity(e, rutina))
                    .toList();

            rutina.setEjercicios(listaEj);
        }

        return rutina;
    }

    public static Socio toEntity(SocioRequestDTO dto) {
        if (dto == null) return null;

        return Socio.builder()
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .dni(dto.getDni())
                .celular(dto.getCelular())
                .build();
    }

    public static Usuario toEntity(UsuarioRequestDTO dto){
        if(dto == null)return null;

        return Usuario.builder()
                .username(dto.getUsername())
                .password(dto.getPassword())
                .email(dto.getEmail())
                .rol(Rol.valueOf(dto.getRol().toUpperCase()))
                .build();
    }
}
