package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.ReglaTarifa;
import com.bombonaje.mini.modelo.TipoHabitacion;
import com.bombonaje.mini.repositorio.ReglaTarifaRepository;
import com.bombonaje.mini.servicio.Cotizacion.PrecioNoche;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * PATRÓN DECORATOR – Componente concreto: el cotizador real, el que CotizadorConMemoria envuelve.
 * Cada noche cuesta lo que diga la regla de mayor prioridad que aplica, o el precio base si ninguna aplica.
 */
@Service
public class CotizadorPorReglas implements Cotizador {

    /** Límite de una consulta: evita que un rango de fechas enorme genere miles de noches. */
    public static final int MAXIMO_NOCHES = 60;

    private final ReglaTarifaRepository reglaTarifaRepository;

    public CotizadorPorReglas(ReglaTarifaRepository reglaTarifaRepository) {
        this.reglaTarifaRepository = reglaTarifaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Cotizacion cotizar(TipoHabitacion tipo, LocalDate desde, LocalDate hasta) {
        validarRango(desde, hasta);
        List<ReglaTarifa> reglas = reglaTarifaRepository.findByTipoHabitacionIdOrderByPrioridadDescIdAsc(tipo.getId());
        List<PrecioNoche> noches = desde.datesUntil(hasta).map(fecha -> precioDeNoche(tipo, reglas, fecha)).toList();
        return Cotizacion.de(noches, tipo.getPorcentajeImpuesto());
    }

    public static void validarRango(LocalDate desde, LocalDate hasta) {
        if (desde == null || hasta == null || !hasta.isAfter(desde)) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada");
        }
        if (ChronoUnit.DAYS.between(desde, hasta) > MAXIMO_NOCHES) {
            throw new IllegalArgumentException("La consulta no puede superar " + MAXIMO_NOCHES + " noches");
        }
    }

    /** PATRÓN STRATEGY: cada regla decide con su criterio si aplica; aquí no se pregunta por el tipo de regla. */
    private static PrecioNoche precioDeNoche(TipoHabitacion tipo, List<ReglaTarifa> reglas, LocalDate fecha) {
        return reglas.stream()
                .filter(regla -> regla.aplicaEn(fecha))
                .findFirst()
                .map(regla -> new PrecioNoche(fecha, regla.aplicarA(tipo.getPrecioBase()), regla.getNombre()))
                .orElseGet(() -> new PrecioNoche(fecha, tipo.getPrecioBase(), null));
    }
}
