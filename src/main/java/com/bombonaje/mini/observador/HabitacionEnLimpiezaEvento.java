package com.bombonaje.mini.observador;

import com.bombonaje.mini.modelo.Habitacion;

import java.time.LocalDateTime;

/**
 * PATRÓN OBSERVER – Evento: el aviso que publica el check-out cuando una habitación queda en limpieza.
 * Lleva solo los datos que necesitan los observadores, no la entidad completa.
 */
public record HabitacionEnLimpiezaEvento(String numeroHabitacion, String tipoHabitacion, LocalDateTime fechaHora) {

    public static HabitacionEnLimpiezaEvento de(Habitacion habitacion) {
        return new HabitacionEnLimpiezaEvento(habitacion.getNumero(), habitacion.getTipo().getNombre(),
                habitacion.getLimpiezaSolicitadaEn());
    }
}
