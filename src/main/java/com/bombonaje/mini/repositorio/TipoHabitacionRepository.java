package com.bombonaje.mini.repositorio;

import com.bombonaje.mini.modelo.TipoHabitacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/** Capa de datos: acceso a la tabla tipos_habitacion. */
public interface TipoHabitacionRepository extends JpaRepository<TipoHabitacion, Long> {

    List<TipoHabitacion> findAllByOrderByNombreAsc();
}
