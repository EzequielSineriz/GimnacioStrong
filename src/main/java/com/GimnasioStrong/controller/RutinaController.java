package com.GimnasioStrong.controller;


import com.GimnasioStrong.dto.RutinaRequestDTO;
import com.GimnasioStrong.dto.RutinaResponseDTO;
import com.GimnasioStrong.service.RutinaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rutinas")
public class RutinaController {

    @Autowired
    private RutinaService rutinaService;



    @PostMapping
    public ResponseEntity<RutinaResponseDTO> crear(@RequestBody RutinaRequestDTO dto) {
        return ResponseEntity.ok(rutinaService.crear(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RutinaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(rutinaService.obtenerPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<RutinaResponseDTO>> listar() {
        return ResponseEntity.ok(rutinaService.listar());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        rutinaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
