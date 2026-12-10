package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.EstadoHabitacion;
import com.bombonaje.mini.modelo.Habitacion;
import com.bombonaje.mini.repositorio.HabitacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Capa de negocio: consultas de habitaciones para la página de inicio. */
@Service
public class HabitacionService {

    private final HabitacionRepository habitaciones;

    public HabitacionService(HabitacionRepository habitaciones) {
        this.habitaciones = habitaciones;
    }

    @Transactional(readOnly = true)
    public List<Habitacion> listar() {
        return habitaciones.findAllByOrderByNumeroAsc();
    }

    /** Cantidad de habitaciones en cada estado, en el orden del enum (para las tarjetas de resumen). */
    @Transactional(readOnly = true)
    public Map<EstadoHabitacion, Long> resumenPorEstado() {
        Map<EstadoHabitacion, Long> resumen = new EnumMap<>(EstadoHabitacion.class);
        for (EstadoHabitacion estado : EstadoHabitacion.values()) {
            resumen.put(estado, 0L);
        }
        habitaciones.findAll().forEach(habitacion -> resumen.merge(habitacion.getEstado(), 1L, Long::sum));
        return resumen;
    }
}
