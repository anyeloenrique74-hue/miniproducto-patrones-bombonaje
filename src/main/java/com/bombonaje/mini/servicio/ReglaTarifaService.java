package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.ReglaTarifa;
import com.bombonaje.mini.modelo.TipoHabitacion;
import com.bombonaje.mini.repositorio.ReglaTarifaRepository;
import com.bombonaje.mini.repositorio.TipoHabitacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Capa de negocio de las reglas de tarifa. Al registrar una regla, ReglaTarifa usa la fábrica
 * (patrón Factory) para crear el criterio (patrón Strategy) que corresponde a su tipo.
 */
@Service
public class ReglaTarifaService {

    private final ReglaTarifaRepository reglas;
    private final TipoHabitacionRepository tipos;

    public ReglaTarifaService(ReglaTarifaRepository reglas, TipoHabitacionRepository tipos) {
        this.reglas = reglas;
        this.tipos = tipos;
    }

    @Transactional(readOnly = true)
    public List<ReglaTarifa> listar() {
        return reglas.findAllByOrderByTipoHabitacionNombreAscPrioridadDescIdAsc();
    }

    @Transactional(readOnly = true)
    public List<TipoHabitacion> tiposDeHabitacion() {
        return tipos.findAllByOrderByNombreAsc();
    }

    @Transactional
    public ReglaTarifa registrar(NuevaReglaTarifa datos) {
        TipoHabitacion tipo = datos.getTipoHabitacionId() == null ? null
                : tipos.findById(datos.getTipoHabitacionId()).orElse(null);
        if (datos.getPrioridad() == null) {
            throw new IllegalArgumentException("Indique la prioridad de la regla");
        }
        return reglas.save(new ReglaTarifa(tipo, datos.getNombre(), datos.getTipo(), datos.getFechaInicio(),
                datos.getFechaFin(), datos.getDiaSemana(), datos.getTipoAjuste(), datos.getPorcentaje(),
                datos.getPrioridad()));
    }
}
