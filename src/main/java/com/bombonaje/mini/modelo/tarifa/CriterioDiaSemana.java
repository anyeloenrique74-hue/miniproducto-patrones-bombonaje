package com.bombonaje.mini.modelo.tarifa;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

/**
 * PATRÓN STRATEGY – estrategia concreta: la regla aplica cada semana en un día fijo.
 */
public record CriterioDiaSemana(DayOfWeek diaSemana) implements CriterioTarifa {

    private static final Locale ESPANOL = Locale.forLanguageTag("es-PE");

    public CriterioDiaSemana {
        if (diaSemana == null) {
            throw new IllegalArgumentException("Seleccione el día de la semana");
        }
    }

    @Override
    public boolean aplicaEn(LocalDate fecha) {
        return fecha.getDayOfWeek() == diaSemana;
    }

    @Override
    public String descripcion() {
        return "Cada " + diaSemana.getDisplayName(TextStyle.FULL, ESPANOL);
    }
}
