package com.bombonaje.mini.controlador;

import com.bombonaje.mini.modelo.ReglaTarifa;
import com.bombonaje.mini.modelo.TipoAjuste;
import com.bombonaje.mini.modelo.tarifa.TipoRegla;
import com.bombonaje.mini.servicio.NuevaReglaTarifa;
import com.bombonaje.mini.servicio.ReglaTarifaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * PATRÓN MVC – Controlador de las reglas de tarifa: recibe el formulario, llama al servicio (modelo)
 * y elige la vista reglas.html. No valida ni calcula nada: eso lo hacen el modelo y la fábrica.
 */
@Controller
@RequestMapping("/reglas")
public class ReglaTarifaController {

    private static final Locale ESPANOL = Locale.forLanguageTag("es-PE");

    private final ReglaTarifaService reglaTarifaService;

    public ReglaTarifaController(ReglaTarifaService reglaTarifaService) {
        this.reglaTarifaService = reglaTarifaService;
    }

    @GetMapping
    public String listar(Model model) {
        return mostrar(model, new NuevaReglaTarifa());
    }

    @PostMapping
    public String registrar(@ModelAttribute("formulario") NuevaReglaTarifa formulario, BindingResult errores,
                            Model model, RedirectAttributes redireccion) {
        if (errores.hasErrors()) {
            model.addAttribute("error", "Revise el campo «" + errores.getFieldErrors().get(0).getField()
                    + "»: tiene un valor no válido");
            return mostrar(model, formulario);
        }
        try {
            ReglaTarifa regla = reglaTarifaService.registrar(formulario);
            redireccion.addFlashAttribute("exito", "Regla «" + regla.getNombre() + "» registrada para "
                    + regla.getTipoHabitacion().getNombre() + ": " + regla.getDescripcionCriterio().toLowerCase(ESPANOL)
                    + ", " + regla.getAjusteTexto() + ".");
            return "redirect:/reglas";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return mostrar(model, formulario);
        }
    }

    private String mostrar(Model model, NuevaReglaTarifa formulario) {
        model.addAttribute("formulario", formulario);
        model.addAttribute("reglas", reglaTarifaService.listar());
        model.addAttribute("tipos", reglaTarifaService.tiposDeHabitacion());
        model.addAttribute("tiposRegla", TipoRegla.values());
        model.addAttribute("ajustes", TipoAjuste.values());
        model.addAttribute("dias", diasDeLaSemana());
        return "reglas";
    }

    private static Map<DayOfWeek, String> diasDeLaSemana() {
        Map<DayOfWeek, String> dias = new LinkedHashMap<>();
        for (DayOfWeek dia : DayOfWeek.values()) {
            String nombre = dia.getDisplayName(TextStyle.FULL, ESPANOL);
            dias.put(dia, nombre.substring(0, 1).toUpperCase(ESPANOL) + nombre.substring(1));
        }
        return dias;
    }
}
