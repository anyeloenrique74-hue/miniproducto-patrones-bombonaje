package com.bombonaje.mini.modelo.tarifa;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * PATRÓN STRATEGY – estrategia concreta: la regla aplica entre dos fechas, ambas incluidas.
 */
public record CriterioTemporada(LocalDate fechaInicio, LocalDate fechaFin) implements CriterioTarifa {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public CriterioTemporada {
        if (fechaInicio == null || fechaFin == null || fechaFin.isBefore(fechaInicio)) {
            throw new IllegalArgumentException("Una temporada requiere fecha de inicio y una fecha de fin igual o posterior");
        }
    }

    @Override
    public boolean aplicaEn(LocalDate fecha) {
        return !fecha.isBefore(fechaInicio) && !fecha.isAfter(fechaFin);
    }

    @Override
    public String descripcion() {
        return "Del " + FORMATO.format(fechaInicio) + " al " + FORMATO.format(fechaFin);
    }
}
