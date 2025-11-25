package com.GimnasioStrong.controller;

import com.GimnasioStrong.dto.MembresiaRequestDTO;
import com.GimnasioStrong.dto.MembresiaResponseDTO;
import com.GimnasioStrong.service.MembresiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/membresias")
public class MembresiaController {
    @Autowired
    private MembresiaService membresiaService;

    @PostMapping
    public ResponseEntity<MembresiaResponseDTO> crear(@RequestBody MembresiaRequestDTO dto) {
        return ResponseEntity.ok(membresiaService.crear(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembresiaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(membresiaService.obtenerPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<MembresiaResponseDTO>> listar() {
        return ResponseEntity.ok(membresiaService.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MembresiaResponseDTO> actualizar(@PathVariable Long id, @RequestBody MembresiaRequestDTO dto) {
        return ResponseEntity.ok(membresiaService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        membresiaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }



    @GetMapping("/activas")
    public ResponseEntity<List<MembresiaResponseDTO>> activas() {
        return ResponseEntity.ok(membresiaService.obtenerActivas());
    }



    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<MembresiaResponseDTO>> porTipo(@PathVariable String tipo) {
        return ResponseEntity.ok(membresiaService.obtenerPorTipo(tipo));
    }
}
