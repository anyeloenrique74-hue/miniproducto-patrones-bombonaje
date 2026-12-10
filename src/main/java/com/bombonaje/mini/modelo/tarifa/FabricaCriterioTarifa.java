package com.bombonaje.mini.modelo.tarifa;

import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * PATRÓN FACTORY (creacional).
 * Problema que resuelve: la regla de tarifa tenía que saber qué criterio crear y qué
 * datos validar para cada tipo, con un if/else repetido al registrar la regla y al leerla
 * de la base de datos. La fábrica concentra esa decisión en un solo lugar: recibe el tipo
 * y los datos, y devuelve la estrategia que corresponde. El switch no tiene default: si se
 * agrega un TipoRegla nuevo, el compilador obliga a decidir aquí qué criterio le toca.
 */
public final class FabricaCriterioTarifa {

    private FabricaCriterioTarifa() {
    }

    public static CriterioTarifa crear(TipoRegla tipo, LocalDate fechaInicio,
                                       LocalDate fechaFin, DayOfWeek diaSemana) {
        if (tipo == null) {
            throw new IllegalArgumentException("Seleccione el tipo de regla");
        }
        return switch (tipo) {
            case TEMPORADA -> new CriterioTemporada(fechaInicio, fechaFin);
            case DIA_SEMANA -> new CriterioDiaSemana(diaSemana);
        };
    }
}
