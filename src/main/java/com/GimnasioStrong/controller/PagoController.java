package com.GimnasioStrong.controller;


import com.GimnasioStrong.dto.PagoRequestDTO;
import com.GimnasioStrong.dto.PagoResponseDTO;
import com.GimnasioStrong.service.PagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @PostMapping
    public ResponseEntity<PagoResponseDTO> crear(@RequestBody PagoRequestDTO dto) {
        return ResponseEntity.ok(pagoService.crearPago(dto));
    }

    @GetMapping
    public ResponseEntity<List<PagoResponseDTO>> listar() {
        return ResponseEntity.ok(pagoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagoResponseDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(pagoService.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pagoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/socio/{id}")
    public ResponseEntity<List<PagoResponseDTO>> pagosPorSocio(@PathVariable Long id) {
        return ResponseEntity.ok(pagoService.obtenerPagosPorSocio(id));
    }

    @GetMapping("/metodo")
    public ResponseEntity<List<PagoResponseDTO>> pagosPorMetodo(@RequestParam String metodo) {
        return ResponseEntity.ok(pagoService.obtenerPagosPorMetodo(metodo));
    }

    @GetMapping("/rango")
    public ResponseEntity<List<PagoResponseDTO>> pagosPorRango(
            @RequestParam LocalDate desde,
            @RequestParam LocalDate hasta
    ) {
        return ResponseEntity.ok(pagoService.obtenerPagosEntreFechas(desde, hasta));
    }
}
