package com.bombonaje.mini.repositorio;

import com.bombonaje.mini.modelo.EstadoHabitacion;
import com.bombonaje.mini.modelo.Habitacion;
import com.bombonaje.mini.modelo.TipoHabitacion;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** La capa de datos carga el subconjunto del diseño de datos (schema.sql) y los datos de ejemplo (data.sql). */
@DataJpaTest
class CapaDatosTest {

    @Autowired
    private TipoHabitacionRepository tipos;

    @Autowired
    private HabitacionRepository habitaciones;

    @Test
    void cargaLosTiposDeHabitacion() {
        assertThat(tipos.findAllByOrderByNombreAsc()).extracting(TipoHabitacion::getNombre)
                .containsExactly("Doble", "Simple");
    }

    @Test
    void cargaLasHabitacionesConSuTipo() {
        List<Habitacion> todas = habitaciones.findAllByOrderByNumeroAsc();
        assertThat(todas).hasSize(8);
        assertThat(todas.get(0).getNumero()).isEqualTo("101");
        assertThat(todas.get(0).getTipo().getNombre()).isEqualTo("Simple");
    }

    @Test
    void filtraLasHabitacionesPorEstado() {
        assertThat(habitaciones.findByEstadoOrderByNumeroAsc(EstadoHabitacion.DISPONIBLE)).hasSize(6);
        assertThat(habitaciones.findByEstadoOrderByNumeroAsc(EstadoHabitacion.OCUPADA))
                .extracting(Habitacion::getNumero).containsExactly("102", "201");
    }
}
