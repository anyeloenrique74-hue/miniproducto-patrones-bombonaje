package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.EstadoHabitacion;
import com.bombonaje.mini.modelo.Habitacion;
import com.bombonaje.mini.observador.HabitacionEnLimpiezaEvento;
import com.bombonaje.mini.repositorio.HabitacionRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * PATRÓN OBSERVER (comportamiento) – Sujeto.
 * Problema que resuelve: el check-out llamaba directamente al servicio que avisa a limpieza, y cada
 * nuevo interesado en ese hecho (bitácora, reportes, etc.) obligaba a modificar y volver a probar este
 * servicio. Ahora el check-out solo publica un evento; los observadores se suscriben por su cuenta y el
 * check-out no sabe quiénes son ni cuántos hay.
 */
@Service
public class CheckOutService {

    private final HabitacionRepository habitaciones;
    private final ApplicationEventPublisher eventos;

    public CheckOutService(HabitacionRepository habitaciones, ApplicationEventPublisher eventos) {
        this.habitaciones = habitaciones;
        this.eventos = eventos;
    }

    /** Habitaciones en las que hay algo que hacer: ocupadas (check-out) o en limpieza. */
    @Transactional(readOnly = true)
    public List<Habitacion> habitacionesPorAtender() {
        return habitaciones.findAllByOrderByNumeroAsc().stream()
                .filter(h -> h.getEstado() == EstadoHabitacion.OCUPADA || h.getEstado() == EstadoHabitacion.EN_LIMPIEZA)
                .toList();
    }

    @Transactional
    public Habitacion registrarCheckOut(String numero) {
        Habitacion habitacion = buscar(numero);
        habitacion.liberarParaLimpieza(LocalDateTime.now());
        // PATRÓN OBSERVER: publica el hecho. Los observadores lo reciben cuando la transacción se confirma.
        eventos.publishEvent(HabitacionEnLimpiezaEvento.de(habitacion));
        return habitacion;
    }

    @Transactional
    public Habitacion terminarLimpieza(String numero) {
        Habitacion habitacion = buscar(numero);
        habitacion.marcarLimpia();
        return habitacion;
    }

    private Habitacion buscar(String numero) {
        return habitaciones.findByNumero(numero)
                .orElseThrow(() -> new IllegalArgumentException("No existe la habitación " + numero));
    }
}
