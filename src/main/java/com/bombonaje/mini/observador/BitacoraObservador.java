package com.bombonaje.mini.observador;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * PATRÓN OBSERVER – Observador 2: deja constancia del check-out en la bitácora de operaciones y en el log.
 * Muestra que un mismo evento puede tener varios interesados: este observador se agregó sin cambiar
 * CheckOutService ni AvisoLimpiezaObservador.
 */
@Component
public class BitacoraObservador {

    private static final Logger log = LoggerFactory.getLogger(BitacoraObservador.class);
    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final List<String> registros = new CopyOnWriteArrayList<>();

    @TransactionalEventListener(fallbackExecution = true)
    public void registrar(HabitacionEnLimpiezaEvento evento) {
        String linea = HORA.format(evento.fechaHora()) + " · Check-out de la habitación " + evento.numeroHabitacion()
                + " (" + evento.tipoHabitacion() + "): pasa a limpieza";
        registros.add(0, linea);
        log.info(linea);
    }

    /** Registros de la bitácora, del más reciente al más antiguo. */
    public List<String> registros() {
        return List.copyOf(registros);
    }
}
