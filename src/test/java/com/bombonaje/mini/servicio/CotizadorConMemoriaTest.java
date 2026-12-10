package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.TipoHabitacion;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** PATRÓN DECORATOR: el decorador responde igual que el cotizador envuelto, pero sin repetir cálculos. */
class CotizadorConMemoriaTest {

    private static final LocalDate DESDE = LocalDate.of(2026, 12, 18);
    private static final LocalDate HASTA = LocalDate.of(2026, 12, 22);

    private final TipoHabitacion simple = tipo(1L, "Simple");
    private final TipoHabitacion doble = tipo(2L, "Doble");

    /** Cotizador falso que cuenta cuántas veces lo llaman. */
    private static class CotizadorQueCuenta implements Cotizador {
        int llamadas;

        @Override
        public Cotizacion cotizar(TipoHabitacion tipo, LocalDate desde, LocalDate hasta) {
            llamadas++;
            return Cotizacion.de(List.of(new Cotizacion.PrecioNoche(desde, tipo.getPrecioBase(), null)), BigDecimal.ZERO);
        }
    }

    @Test
    void laMismaConsultaSeCalculaUnaSolaVez() {
        CotizadorQueCuenta real = new CotizadorQueCuenta();
        CotizadorConMemoria decorador = new CotizadorConMemoria(real);

        Cotizacion primera = decorador.cotizar(simple, DESDE, HASTA);
        Cotizacion segunda = decorador.cotizar(simple, DESDE, HASTA);

        assertThat(real.llamadas).isEqualTo(1);
        assertThat(segunda).isSameAs(primera);
        assertThat(decorador.cotizacionesCalculadas()).isEqualTo(1);
    }

    @Test
    void otroTipoUOtrasFechasSeCalculanAparte() {
        CotizadorQueCuenta real = new CotizadorQueCuenta();
        CotizadorConMemoria decorador = new CotizadorConMemoria(real);

        decorador.cotizar(simple, DESDE, HASTA);
        decorador.cotizar(doble, DESDE, HASTA);
        decorador.cotizar(simple, DESDE, HASTA.plusDays(1));

        assertThat(real.llamadas).isEqualTo(3);
    }

    @Test
    void devuelveLoMismoQueElCotizadorEnvuelto() {
        Cotizacion directa = new CotizadorQueCuenta().cotizar(doble, DESDE, HASTA);
        Cotizacion decorada = new CotizadorConMemoria(new CotizadorQueCuenta()).cotizar(doble, DESDE, HASTA);

        assertThat(decorada).isEqualTo(directa);
    }

    private static TipoHabitacion tipo(Long id, String nombre) {
        TipoHabitacion tipo = new TipoHabitacion(nombre, null, 2, 1, new BigDecimal("90.00"), new BigDecimal("18.00"));
        ReflectionTestUtils.setField(tipo, "id", id);
        return tipo;
    }
}
