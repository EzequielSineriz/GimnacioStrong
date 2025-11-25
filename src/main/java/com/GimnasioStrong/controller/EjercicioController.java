package com.GimnasioStrong.controller;


import com.GimnasioStrong.dto.EjercicioRequestDTO;
import com.GimnasioStrong.dto.EjercicioResponseDTO;
import com.GimnasioStrong.service.EjercicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ejercicios")
public class EjercicioController {

    @Autowired
    private EjercicioService ejercicioService;

    @PostMapping
    public ResponseEntity<EjercicioResponseDTO> crear(@RequestBody EjercicioRequestDTO dto) {
        return ResponseEntity.ok(ejercicioService.crear(dto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<EjercicioResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ejercicioService.obtenerPorId(id));
    }



    @GetMapping
    public ResponseEntity<List<EjercicioResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(ejercicioService.obtenerTodos());
    }

    @GetMapping("/rutina/{rutinaId}")
    public ResponseEntity<List<EjercicioResponseDTO>> listarPorRutina(@PathVariable Long rutinaId) {
        return ResponseEntity.ok(ejercicioService.listarPorRutina(rutinaId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ejercicioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<EjercicioResponseDTO> actualizar(
            @PathVariable Long id,
            @RequestBody EjercicioRequestDTO dto) {

        return ResponseEntity.ok(ejercicioService.actualizarEjercicio(id, dto));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<EjercicioResponseDTO>> buscarPorNombre(
            @RequestParam String nombre) {
        return ResponseEntity.ok(ejercicioService.buscarPorNombre(nombre));
    }

    @GetMapping("/rutina/{rutinaId}/detalles")
    public ResponseEntity<List<EjercicioResponseDTO>> buscarPorRutina(
            @PathVariable Long rutinaId) {

        return ResponseEntity.ok(ejercicioService.buscarPorRutina(rutinaId));
    }

}
