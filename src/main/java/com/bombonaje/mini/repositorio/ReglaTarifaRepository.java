package com.bombonaje.mini.repositorio;

import com.bombonaje.mini.modelo.ReglaTarifa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/** Capa de datos: acceso a la tabla reglas_tarifa. */
public interface ReglaTarifaRepository extends JpaRepository<ReglaTarifa, Long> {

    /** Reglas de un tipo de habitación, de mayor a menor prioridad (la primera que aplica define el precio). */
    List<ReglaTarifa> findByTipoHabitacionIdOrderByPrioridadDescIdAsc(Long tipoHabitacionId);

    List<ReglaTarifa> findAllByOrderByTipoHabitacionNombreAscPrioridadDescIdAsc();
}
