package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.TipoHabitacion;

import java.time.LocalDate;

/**
 * PATRÓN DECORATOR – Componente: la interfaz que comparten el cotizador real (CotizadorPorReglas)
 * y su decorador (CotizadorConMemoria). Quien cotiza depende de esta interfaz, no de una clase concreta.
 */
public interface Cotizador {

    /** Precio de las noches del rango [desde, hasta): la noche de la fecha de salida no se cobra. */
    Cotizacion cotizar(TipoHabitacion tipo, LocalDate desde, LocalDate hasta);
}
