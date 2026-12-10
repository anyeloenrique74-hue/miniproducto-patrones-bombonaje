package com.bombonaje.mini.observador;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * PATRÓN OBSERVER – Observador 1: arma los avisos que ve el personal de limpieza.
 * Escucha después de que la transacción del check-out se confirma (AFTER_COMMIT): si el check-out
 * falla y se revierte, no se envía un aviso falso.
 *
 * PATRÓN SINGLETON (creacional, lo aplica Spring): este bean tiene una sola instancia compartida por
 * todas las peticiones, así todos ven la misma lista de avisos. Riesgo de usarlo mal: su estado lo
 * comparten varios hilos a la vez; por eso la lista es CopyOnWriteArrayList y no un ArrayList común.
 */
@Component
public class AvisoLimpiezaObservador {

    private final List<AvisoLimpieza> avisos = new CopyOnWriteArrayList<>();

    @TransactionalEventListener(fallbackExecution = true)
    public void alQuedarEnLimpieza(HabitacionEnLimpiezaEvento evento) {
        avisos.add(0, new AvisoLimpieza(evento.numeroHabitacion(),
                "Check-out registrado: la habitación requiere limpieza", evento.fechaHora()));
    }

    /** Avisos recibidos, del más reciente al más antiguo. */
    public List<AvisoLimpieza> avisos() {
        return List.copyOf(avisos);
    }

    public record AvisoLimpieza(String numeroHabitacion, String mensaje, LocalDateTime fechaHora) {
    }
}
