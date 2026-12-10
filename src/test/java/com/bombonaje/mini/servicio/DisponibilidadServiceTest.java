package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.TipoHabitacion;
import com.bombonaje.mini.repositorio.TipoHabitacionRepository;
import com.bombonaje.mini.servicio.Cotizacion.PrecioNoche;
import com.bombonaje.mini.servicio.DisponibilidadService.ResultadoDisponibilidad;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Cotización con las reglas de ejemplo y consulta de disponibilidad con el decorador. */
@DataJpaTest
@Import({CotizadorPorReglas.class, DisponibilidadService.class})
class DisponibilidadServiceTest {

    @Autowired
    private CotizadorPorReglas cotizador;

    @Autowired
    private DisponibilidadService disponibilidad;

    @Autowired
    private TipoHabitacionRepository tipos;

    @Test
    void cadaNocheUsaLaReglaDeMayorPrioridadQueAplica() {
        TipoHabitacion simple = tipos.findAllByOrderByNombreAsc().get(1);
        // viernes 18, sábado 19, domingo 20 y lunes 21 de diciembre de 2026 (el 22 es la salida)
        Cotizacion cotizacion = cotizador.cotizar(simple, LocalDate.of(2026, 12, 18), LocalDate.of(2026, 12, 22));

        assertThat(cotizacion.noches()).extracting(PrecioNoche::reglaAplicada)
                .containsExactly("Viernes", "Sábado", "Fiestas de fin de año", "Fiestas de fin de año");
        assertThat(cotizacion.subtotal()).isEqualByComparingTo("276.00");
        assertThat(cotizacion.impuesto()).isEqualByComparingTo("49.68");
        assertThat(cotizacion.total()).isEqualByComparingTo("325.68");
    }

    @Test
    void laDisponibilidadCalculaUnaCotizacionPorTipoYReutilizaLasDemas() {
        ResultadoDisponibilidad resultado = disponibilidad.consultar(LocalDate.of(2026, 12, 18), LocalDate.of(2026, 12, 22));

        assertThat(resultado.habitaciones()).hasSize(6);
        assertThat(resultado.cotizacionesCalculadas()).isEqualTo(2);
        assertThat(resultado.reutilizadas()).isEqualTo(4);
    }

    @Test
    void rechazaUnaSalidaAnteriorALaEntrada() {
        assertThatThrownBy(() -> disponibilidad.consultar(LocalDate.of(2026, 12, 22), LocalDate.of(2026, 12, 18)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("La fecha de salida debe ser posterior a la de entrada");
    }
}
