package com.bombonaje.mini.controlador;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/** PATRÓN MVC: cada opción del menú llega a su controlador y este devuelve su vista. */
@SpringBootTest
@AutoConfigureTestDatabase
@AutoConfigureMockMvc
class NavegacionMvcTest {

    @Autowired
    private MockMvc mvc;

    @ParameterizedTest(name = "{0} muestra la vista {1}")
    @CsvSource({
            "/, inicio",
            "/reglas, reglas",
            "/disponibilidad?desde=2026-12-18&hasta=2026-12-22, disponibilidad",
            "/check-out, check-out"
    })
    void cadaOpcionDelMenuMuestraSuVista(String ruta, String vista) throws Exception {
        mvc.perform(get(ruta)).andExpect(status().isOk()).andExpect(view().name(vista));
    }

    @Test
    void elInicioPresentaLasFuncionesConSusPatrones() throws Exception {
        mvc.perform(get("/"))
                .andExpect(content().string(containsString("Factory · creacional")))
                .andExpect(content().string(containsString("Decorator · estructural")))
                .andExpect(content().string(containsString("Observer · comportamiento")));
    }
}
