
package com.biblioteca.multas.controller;

import com.biblioteca.multas.dto.MultaRequest;
import com.biblioteca.multas.dto.MultaResponse;
import com.biblioteca.multas.service.MultaService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/multas")
public class MultaController {

    private final MultaService multaService;

    public MultaController(MultaService multaService) {
        this.multaService = multaService;
    }

    @PostMapping("/calcular")
    public ResponseEntity<?> calcularMulta(@RequestBody MultaRequest solicitud) {

        try {
            MultaResponse respuesta = multaService.calcularMulta(solicitud);

            return ResponseEntity.ok(respuesta);

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}
