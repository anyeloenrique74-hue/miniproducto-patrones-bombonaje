package com.bombonaje.mini.modelo.tarifa;

import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** PATRÓN FACTORY: la fábrica devuelve la estrategia que corresponde al tipo de regla. */
class FabricaCriterioTarifaTest {

    @Test
    void creaUnCriterioDeTemporadaConSusFechas() {
        CriterioTarifa criterio = FabricaCriterioTarifa.crear(TipoRegla.TEMPORADA,
                LocalDate.of(2027, 2, 1), LocalDate.of(2027, 3, 31), DayOfWeek.MONDAY);
        assertThat(criterio).isInstanceOf(CriterioTemporada.class);
        assertThat(criterio.fechaInicio()).isEqualTo(LocalDate.of(2027, 2, 1));
        assertThat(criterio.diaSemana()).as("el día no corresponde a una temporada y se descarta").isNull();
    }

    @Test
    void creaUnCriterioDeDiaDeLaSemana() {
        CriterioTarifa criterio = FabricaCriterioTarifa.crear(TipoRegla.DIA_SEMANA, null, null, DayOfWeek.SATURDAY);
        assertThat(criterio).isInstanceOf(CriterioDiaSemana.class);
        assertThat(criterio.diaSemana()).isEqualTo(DayOfWeek.SATURDAY);
        assertThat(criterio.fechaInicio()).isNull();
    }

    @Test
    void validaLosDatosQueNecesitaCadaTipo() {
        assertThatThrownBy(() -> FabricaCriterioTarifa.crear(TipoRegla.TEMPORADA, null, null, null))
                .hasMessageContaining("Una temporada requiere");
        assertThatThrownBy(() -> FabricaCriterioTarifa.crear(TipoRegla.DIA_SEMANA, null, null, null))
                .hasMessage("Seleccione el día de la semana");
    }

    @Test
    void exigeElTipoDeRegla() {
        assertThatThrownBy(() -> FabricaCriterioTarifa.crear(null, null, null, DayOfWeek.FRIDAY))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Seleccione el tipo de regla");
    }
}
