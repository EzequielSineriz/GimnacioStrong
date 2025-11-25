package com.GimnasioStrong.controller;


import com.GimnasioStrong.dto.SocioRequestDTO;
import com.GimnasioStrong.dto.SocioResponseDTO;
import com.GimnasioStrong.mapper.Mapper;
import com.GimnasioStrong.model.Socio;
import com.GimnasioStrong.service.SocioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/socios")
public class SocioController {

    @Autowired
    private SocioService socioService;

    @PostMapping
    public ResponseEntity<SocioResponseDTO> crear(@RequestBody SocioRequestDTO dto) {
        return ResponseEntity.ok(socioService.crear(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SocioResponseDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(socioService.obtenerPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<SocioResponseDTO>> listar() {
        return ResponseEntity.ok(socioService.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<SocioResponseDTO> actualizar(@PathVariable Long id, @RequestBody SocioRequestDTO dto) {
        return ResponseEntity.ok(socioService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        socioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/dni/{dni}")
    public ResponseEntity<SocioResponseDTO> getByDni(@PathVariable String dni) {
        return socioService.buscarPorDni(dni)
                .map(socio -> ResponseEntity.ok( Mapper.toDTO(socio) ))
                .orElse(ResponseEntity.notFound().build());
    }

   // @GetMapping("/email/{email}")
    //public ResponseEntity<Socio> getByEmail(@PathVariable String email) {
    //    return socioService.buscarPorEmail(email)
     //           .map(ResponseEntity::ok)
     //           .orElse(ResponseEntity.notFound().build());
   // }

    @GetMapping("/activos")
    public ResponseEntity<List<SocioResponseDTO>> getActivos() {
        return ResponseEntity.ok(
                socioService.obtenerSociosActivos()
                        .stream()
                        .map(Mapper::toDTO)
                        .toList()
        );
    }
}
