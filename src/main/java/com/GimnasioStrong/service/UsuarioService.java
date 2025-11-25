package com.GimnasioStrong.service;

import com.GimnasioStrong.dto.UsuarioRequestDTO;
import com.GimnasioStrong.dto.UsuarioResponseDTO;
import com.GimnasioStrong.exception.ResourceNotFoundException;
import com.GimnasioStrong.mapper.Mapper;
import com.GimnasioStrong.model.Rol;
import com.GimnasioStrong.model.Usuario;
import com.GimnasioStrong.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UsuarioService {


    @Autowired
    private UsuarioRepository usuarioRepository;


    //private PasswordEncoder passwordEncoder;

    public UsuarioResponseDTO crear(UsuarioRequestDTO dto) {

        Usuario usuario = Mapper.toEntity(dto);

        // Encriptar contraseña
        //usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        usuario.setPassword(dto.getPassword());

        usuarioRepository.save(usuario);

        return Mapper.toDTO(usuario);
    }

    public UsuarioResponseDTO obtenerPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        return Mapper.toDTO(usuario);
    }

    public List<UsuarioResponseDTO> listar() {
        return usuarioRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    public UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO dto) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        usuario.setUsername(dto.getUsername());
        usuario.setEmail(dto.getEmail());
        usuario.setRol(Rol.valueOf(dto.getRol().toUpperCase()));

        if (dto.getPassword() != null) {
            //usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
            usuario.setPassword(dto.getPassword());
        }

        usuarioRepository.save(usuario);

        return Mapper.toDTO(usuario);
    }

    public void eliminar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        usuarioRepository.delete(usuario);
    }
}
