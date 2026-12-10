package com.bombonaje.mini.repositorio;

import com.bombonaje.mini.modelo.EstadoHabitacion;
import com.bombonaje.mini.modelo.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/** Capa de datos: acceso a la tabla habitaciones. */
public interface HabitacionRepository extends JpaRepository<Habitacion, Long> {

    List<Habitacion> findAllByOrderByNumeroAsc();

    List<Habitacion> findByEstadoOrderByNumeroAsc(EstadoHabitacion estado);

    Optional<Habitacion> findByNumero(String numero);
}
