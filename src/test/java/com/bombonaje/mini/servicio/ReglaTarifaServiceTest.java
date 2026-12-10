package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.ReglaTarifa;
import com.bombonaje.mini.modelo.TipoAjuste;
import com.bombonaje.mini.modelo.tarifa.TipoRegla;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Registro de reglas: la regla usa la fábrica para crear su criterio y se guarda con sus datos. */
@DataJpaTest
@Import(ReglaTarifaService.class)
class ReglaTarifaServiceTest {

    @Autowired
    private ReglaTarifaService servicio;

    @Test
    void listaLasReglasDeEjemplo() {
        assertThat(servicio.listar()).hasSize(8);
    }

    @Test
    void registraUnaTemporadaYReconstruyeSuCriterio() {
        ReglaTarifa guardada = servicio.registrar(datos(TipoRegla.TEMPORADA, LocalDate.of(2027, 3, 28), LocalDate.of(2027, 4, 4)));

        assertThat(guardada.getId()).isNotNull();
        assertThat(guardada.getDescripcionCriterio()).isEqualTo("Del 28/03/2027 al 04/04/2027");
        assertThat(guardada.aplicaEn(LocalDate.of(2027, 4, 1))).isTrue();
        assertThat(guardada.aplicarA(new BigDecimal("90.00"))).isEqualByComparingTo("103.50");
        assertThat(servicio.listar()).hasSize(9);
    }

    @Test
    void rechazaUnaReglaPorDiaSinElDia() {
        assertThatThrownBy(() -> servicio.registrar(datos(TipoRegla.DIA_SEMANA, null, null)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Seleccione el día de la semana");
    }

    private NuevaReglaTarifa datos(TipoRegla tipo, LocalDate inicio, LocalDate fin) {
        NuevaReglaTarifa datos = new NuevaReglaTarifa();
        datos.setTipoHabitacionId(servicio.tiposDeHabitacion().get(0).getId());
        datos.setNombre("Semana Santa");
        datos.setTipo(tipo);
        datos.setFechaInicio(inicio);
        datos.setFechaFin(fin);
        datos.setTipoAjuste(TipoAjuste.INCREMENTO);
        datos.setPorcentaje(new BigDecimal("15"));
        datos.setPrioridad(5);
        return datos;
    }
}
