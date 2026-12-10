package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.EstadoHabitacion;
import com.bombonaje.mini.modelo.Habitacion;
import com.bombonaje.mini.repositorio.HabitacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/** Capa de negocio: habitaciones libres y el precio de la estadía para un rango de fechas. */
@Service
public class DisponibilidadService {

    private final HabitacionRepository habitaciones;
    private final Cotizador cotizador;

    public DisponibilidadService(HabitacionRepository habitaciones, Cotizador cotizador) {
        this.habitaciones = habitaciones;
        this.cotizador = cotizador;
    }

    @Transactional(readOnly = true)
    public ResultadoDisponibilidad consultar(LocalDate desde, LocalDate hasta) {
        CotizadorPorReglas.validarRango(desde, hasta);
        // PATRÓN DECORATOR: se envuelve al cotizador real solo durante esta consulta. Para el resto del
        // código sigue siendo un Cotizador; la diferencia es que ya no repite cálculos iguales.
        CotizadorConMemoria cotizadorConMemoria = new CotizadorConMemoria(cotizador);
        List<HabitacionCotizada> filas = habitaciones.findByEstadoOrderByNumeroAsc(EstadoHabitacion.DISPONIBLE).stream()
                .map(h -> new HabitacionCotizada(h, cotizadorConMemoria.cotizar(h.getTipo(), desde, hasta)))
                .toList();
        return new ResultadoDisponibilidad(filas, cotizadorConMemoria.cotizacionesCalculadas());
    }

    public record HabitacionCotizada(Habitacion habitacion, Cotizacion cotizacion) {
    }

    public record ResultadoDisponibilidad(List<HabitacionCotizada> habitaciones, int cotizacionesCalculadas) {

        /** Cotizaciones que el decorador respondió de memoria, sin volver a calcular. */
        public int reutilizadas() {
            return habitaciones.size() - cotizacionesCalculadas;
        }
    }
}
