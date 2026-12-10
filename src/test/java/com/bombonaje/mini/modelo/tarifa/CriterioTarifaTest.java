package com.bombonaje.mini.modelo.tarifa;

import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** PATRÓN STRATEGY: cada criterio decide por su cuenta si aplica en una fecha. */
class CriterioTarifaTest {

    private final CriterioTarifa fiestas = new CriterioTemporada(LocalDate.of(2026, 12, 20), LocalDate.of(2027, 1, 2));
    private final CriterioTarifa viernes = new CriterioDiaSemana(DayOfWeek.FRIDAY);

    @Test
    void laTemporadaIncluyeSusDosExtremos() {
        assertThat(fiestas.aplicaEn(LocalDate.of(2026, 12, 20))).isTrue();
        assertThat(fiestas.aplicaEn(LocalDate.of(2027, 1, 2))).isTrue();
    }

    @Test
    void laTemporadaNoAplicaFueraDeSuRango() {
        assertThat(fiestas.aplicaEn(LocalDate.of(2026, 12, 19))).isFalse();
        assertThat(fiestas.aplicaEn(LocalDate.of(2027, 1, 3))).isFalse();
    }

    @Test
    void laTemporadaRechazaUnaFechaDeFinAnterior() {
        assertThatThrownBy(() -> new CriterioTemporada(LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 1)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Una temporada requiere");
    }

    @Test
    void elDiaDeLaSemanaSoloAplicaEseDia() {
        assertThat(viernes.aplicaEn(LocalDate.of(2026, 12, 18))).isTrue();
        assertThat(viernes.aplicaEn(LocalDate.of(2026, 12, 19))).isFalse();
    }

    @Test
    void elDiaDeLaSemanaEsObligatorio() {
        assertThatThrownBy(() -> new CriterioDiaSemana(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Seleccione el día de la semana");
    }

    @Test
    void cadaCriterioSeDescribeASiMismo() {
        assertThat(fiestas.descripcion()).isEqualTo("Del 20/12/2026 al 02/01/2027");
        assertThat(viernes.descripcion()).isEqualTo("Cada viernes");
    }
}
