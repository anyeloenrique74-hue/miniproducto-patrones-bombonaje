package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.EstadoHabitacion;
import com.bombonaje.mini.observador.AvisoLimpiezaObservador;
import com.bombonaje.mini.observador.BitacoraObservador;
import com.bombonaje.mini.repositorio.HabitacionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.support.TransactionTemplate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** PATRÓN OBSERVER: el check-out publica un evento y los dos observadores lo reciben tras confirmar. */
@SpringBootTest
@AutoConfigureTestDatabase
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class CheckOutObserverTest {

    @Autowired
    private CheckOutService checkOut;

    @Autowired
    private AvisoLimpiezaObservador avisoLimpieza;

    @Autowired
    private BitacoraObservador bitacora;

    @Autowired
    private HabitacionRepository habitaciones;

    @Autowired
    private TransactionTemplate transaccion;

    @Test
    void elCheckOutNotificaALosDosObservadores() {
        int avisosAntes = avisoLimpieza.avisos().size();
        int registrosAntes = bitacora.registros().size();

        checkOut.registrarCheckOut("102");

        assertThat(avisoLimpieza.avisos()).hasSize(avisosAntes + 1);
        assertThat(avisoLimpieza.avisos().get(0).numeroHabitacion()).isEqualTo("102");
        assertThat(bitacora.registros()).hasSize(registrosAntes + 1);
        assertThat(bitacora.registros().get(0)).contains("habitación 102");
        assertThat(estadoDe("102")).isEqualTo(EstadoHabitacion.EN_LIMPIEZA);

        checkOut.terminarLimpieza("102");
        assertThat(estadoDe("102")).isEqualTo(EstadoHabitacion.DISPONIBLE);
    }

    @Test
    void unCheckOutRechazadoNoNotifica() {
        int avisosAntes = avisoLimpieza.avisos().size();

        assertThatThrownBy(() -> checkOut.registrarCheckOut("101"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("La habitación 101 no está ocupada");
        assertThat(avisoLimpieza.avisos()).hasSize(avisosAntes);
    }

    @Test
    void siLaTransaccionSeRevierteNoHayAvisoFalso() {
        int avisosAntes = avisoLimpieza.avisos().size();
        int registrosAntes = bitacora.registros().size();

        transaccion.executeWithoutResult(estado -> {
            checkOut.registrarCheckOut("201");
            estado.setRollbackOnly();
        });

        assertThat(avisoLimpieza.avisos()).hasSize(avisosAntes);
        assertThat(bitacora.registros()).hasSize(registrosAntes);
        assertThat(estadoDe("201")).isEqualTo(EstadoHabitacion.OCUPADA);
    }

    private EstadoHabitacion estadoDe(String numero) {
        return habitaciones.findByNumero(numero).orElseThrow().getEstado();
    }
}
