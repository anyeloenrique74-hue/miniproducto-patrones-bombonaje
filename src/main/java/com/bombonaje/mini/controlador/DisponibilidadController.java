package com.bombonaje.mini.controlador;

import com.bombonaje.mini.servicio.DisponibilidadService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

/**
 * PATRÓN MVC – Controlador de disponibilidad: lee las fechas de la consulta, pide el resultado al
 * servicio (modelo) y elige la vista disponibilidad.html.
 */
@Controller
public class DisponibilidadController {

    private final DisponibilidadService disponibilidadService;

    public DisponibilidadController(DisponibilidadService disponibilidadService) {
        this.disponibilidadService = disponibilidadService;
    }

    @GetMapping("/disponibilidad")
    public String consultar(@RequestParam(required = false) LocalDate desde,
                            @RequestParam(required = false) LocalDate hasta, Model model) {
        LocalDate entrada = desde != null ? desde : LocalDate.now();
        LocalDate salida = hasta != null ? hasta : entrada.plusDays(3);
        model.addAttribute("desde", entrada);
        model.addAttribute("hasta", salida);
        try {
            model.addAttribute("resultado", disponibilidadService.consultar(entrada, salida));
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
        }
        return "disponibilidad";
    }
}
