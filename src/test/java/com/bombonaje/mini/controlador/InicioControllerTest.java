package com.bombonaje.mini.controlador;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/** MVC: el controlador pone los datos en el modelo, elige la vista y la vista los muestra. */
@SpringBootTest
@AutoConfigureTestDatabase
@AutoConfigureMockMvc
class InicioControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void laPaginaDeInicioMuestraLasHabitaciones() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("inicio"))
                .andExpect(model().attribute("habitaciones", hasSize(8)))
                .andExpect(content().string(containsString("Estado de las habitaciones")))
                .andExpect(content().string(containsString("Vista al jardín")));
    }
}
