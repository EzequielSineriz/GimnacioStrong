package com.GimnasioStrong.controller;

import com.GimnasioStrong.dto.EntrenadorRequestDTO;
import com.GimnasioStrong.dto.EntrenadorResponseDTO;
import com.GimnasioStrong.service.EntrenadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entrenadores")
public class EntrenadorController {

    @Autowired
    private EntrenadorService entrenadorService;


    @PostMapping
    public ResponseEntity<EntrenadorResponseDTO> crear(@RequestBody EntrenadorRequestDTO dto) {
        return ResponseEntity.ok(entrenadorService.crear(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntrenadorResponseDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(entrenadorService.obtenerPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<EntrenadorResponseDTO>> listar() {
        return ResponseEntity.ok(entrenadorService.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntrenadorResponseDTO> actualizar(@PathVariable Long id, @RequestBody EntrenadorRequestDTO dto) {
        return ResponseEntity.ok(entrenadorService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        entrenadorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<EntrenadorResponseDTO>> buscarPorEspecialidad(
            @RequestParam String especialidad) {
        return ResponseEntity.ok(entrenadorService.buscarPorEspecialidad(especialidad));
    }
}
