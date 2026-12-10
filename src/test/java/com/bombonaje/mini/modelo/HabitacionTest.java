package com.bombonaje.mini.modelo;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Reglas del modelo: solo una habitación ocupada hace check-out y solo una en limpieza se marca limpia. */
class HabitacionTest {

    private final Habitacion libre = new Habitacion("101", 1,
            new TipoHabitacion("Simple", null, 1, 1, new BigDecimal("60.00"), new BigDecimal("18.00")), null);

    @Test
    void noHaceCheckOutDeUnaHabitacionLibre() {
        assertThatThrownBy(() -> libre.liberarParaLimpieza(LocalDateTime.now()))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("La habitación 101 no está ocupada");
    }

    @Test
    void noMarcaLimpiaUnaHabitacionQueNoEstaEnLimpieza() {
        assertThatThrownBy(libre::marcarLimpia)
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("La habitación 101 no está en limpieza");
    }
}
