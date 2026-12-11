
package com.biblioteca.multas.service;

import com.biblioteca.multas.dto.MultaRequest;
import com.biblioteca.multas.dto.MultaResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class MultaService {

    // Tarifas por día según la sección del libro
    private final Map<String, Double> tarifas = Map.of(
            "INFANTIL", 3.00,
            "GENERAL", 5.00,
            "REFERENCIA", 8.00,
            "CIENCIA", 7.00,
            "HISTORIA", 6.00
    );

    public MultaResponse calcularMulta(MultaRequest solicitud) {

        // Validar que existan los datos
        if (solicitud == null || solicitud.getSeccion() == null
                || solicitud.getSeccion().isBlank()) {
            throw new IllegalArgumentException("La sección es obligatoria");
        }

        // Validar los días de atraso
        if (solicitud.getDiasAtraso() < 0) {
            throw new IllegalArgumentException("Los días de atraso no pueden ser negativos");
        }

        // Obtener la sección en mayúsculas
        String seccion = solicitud.getSeccion().trim().toUpperCase();

        // Buscar la tarifa de la sección
        Double multaPorDia = tarifas.get(seccion);

        if (multaPorDia == null) {
            throw new IllegalArgumentException("La sección no existe: " + seccion);
        }

        // Calcular el total
        double multaTotal = multaPorDia * solicitud.getDiasAtraso();

        // Devolver el resultado
        return new MultaResponse(
                seccion,
                multaPorDia,
                solicitud.getDiasAtraso(),
                multaTotal
        );
    }
}
