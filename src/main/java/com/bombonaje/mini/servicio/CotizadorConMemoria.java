package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.TipoHabitacion;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * PATRÓN DECORATOR (estructural).
 * Problema que resuelve: al consultar la disponibilidad, varias habitaciones del mismo tipo piden la
 * misma cotización, y cada una repetía la lectura de reglas y el cálculo noche por noche.
 * El decorador envuelve a cualquier Cotizador, recuerda cada resultado por (tipo, desde, hasta) y lo
 * reutiliza. Agrega esa responsabilidad sin modificar CotizadorPorReglas ni a quien lo usa, porque los
 * dos implementan la misma interfaz.
 * Se crea uno por consulta: así nunca guarda precios viejos si luego alguien cambia una regla.
 */
public class CotizadorConMemoria implements Cotizador {

    private final Cotizador envuelto;
    private final Map<Clave, Cotizacion> memoria = new HashMap<>();
    private int cotizacionesCalculadas;

    public CotizadorConMemoria(Cotizador envuelto) {
        this.envuelto = envuelto;
    }

    @Override
    public Cotizacion cotizar(TipoHabitacion tipo, LocalDate desde, LocalDate hasta) {
        return memoria.computeIfAbsent(new Clave(tipo.getId(), desde, hasta), clave -> {
            cotizacionesCalculadas++;
            return envuelto.cotizar(tipo, desde, hasta);
        });
    }

    /** Cuántas veces se llamó al cotizador envuelto (las demás consultas se respondieron de memoria). */
    public int cotizacionesCalculadas() {
        return cotizacionesCalculadas;
    }

    private record Clave(Long tipoId, LocalDate desde, LocalDate hasta) {
    }
}
