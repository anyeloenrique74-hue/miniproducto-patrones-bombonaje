package com.bombonaje.mini.controlador;

import com.bombonaje.mini.servicio.HabitacionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * PATRÓN MVC – Controlador de la página de inicio.
 * Problema que resuelve MVC: que la pantalla no mezcle presentación y lógica. El controlador recibe
 * la petición, pide los datos al modelo (servicios y entidades) y elige la vista (plantilla Thymeleaf).
 * La vista solo muestra lo que recibe; cambiar su diseño no toca las reglas del negocio.
 */
@Controller
public class InicioController {

    private final HabitacionService habitacionService;

    public InicioController(HabitacionService habitacionService) {
        this.habitacionService = habitacionService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("habitaciones", habitacionService.listar());
        model.addAttribute("resumen", habitacionService.resumenPorEstado());
        return "inicio";
    }
}
