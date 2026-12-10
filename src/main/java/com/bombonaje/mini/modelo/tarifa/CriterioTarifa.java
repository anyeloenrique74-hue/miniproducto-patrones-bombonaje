package com.bombonaje.mini.modelo.tarifa;

import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * PATRÓN STRATEGY (comportamiento).
 * Problema que resuelve: una regla de tarifa decidía si aplicaba en una noche con un if/else según
 * su tipo (temporada o día de la semana), y cada tipo nuevo obligaba a tocar ese if/else.
 * Ahora cada criterio es una estrategia que encapsula su propia condición; la regla solo le pregunta
 * "¿aplicas en esta fecha?". Un criterio nuevo es una clase nueva, sin cambiar las que ya existen.
 */
public interface CriterioTarifa {

    /** Indica si la regla aplica en la noche de esa fecha. */
    boolean aplicaEn(LocalDate fecha);

    /** Texto para la vista, por ejemplo "Cada viernes" o "Del 20/12/2026 al 02/01/2027". */
    String descripcion();

    /** Datos que la regla guarda en la base de datos; cada estrategia devuelve solo los suyos. */
    default LocalDate fechaInicio() {
        return null;
    }

    default LocalDate fechaFin() {
        return null;
    }

    default DayOfWeek diaSemana() {
        return null;
    }
}
