package com.bombonaje.mini.controlador;

import com.bombonaje.mini.observador.AvisoLimpiezaObservador;
import com.bombonaje.mini.observador.BitacoraObservador;
import com.bombonaje.mini.servicio.CheckOutService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * PATRÓN MVC – Controlador de check-out y limpieza: atiende los botones de la vista, llama al servicio
 * (modelo) y vuelve a mostrar la vista check-out.html con lo que registraron los observadores.
 */
@Controller
@RequestMapping("/check-out")
public class CheckOutController {

    private final CheckOutService checkOutService;
    private final AvisoLimpiezaObservador avisoLimpieza;
    private final BitacoraObservador bitacora;

    public CheckOutController(CheckOutService checkOutService, AvisoLimpiezaObservador avisoLimpieza,
                              BitacoraObservador bitacora) {
        this.checkOutService = checkOutService;
        this.avisoLimpieza = avisoLimpieza;
        this.bitacora = bitacora;
    }

    @GetMapping
    public String ver(Model model) {
        model.addAttribute("habitaciones", checkOutService.habitacionesPorAtender());
        model.addAttribute("avisos", avisoLimpieza.avisos());
        model.addAttribute("bitacora", bitacora.registros());
        return "check-out";
    }

    @PostMapping("/{numero}")
    public String registrarCheckOut(@PathVariable String numero, RedirectAttributes redireccion) {
        try {
            checkOutService.registrarCheckOut(numero);
            redireccion.addFlashAttribute("exito", "Check-out registrado: la habitación " + numero + " pasó a limpieza.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            redireccion.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/check-out";
    }

    @PostMapping("/{numero}/limpia")
    public String terminarLimpieza(@PathVariable String numero, RedirectAttributes redireccion) {
        try {
            checkOutService.terminarLimpieza(numero);
            redireccion.addFlashAttribute("exito", "La habitación " + numero + " está limpia y vuelve a estar disponible.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            redireccion.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/check-out";
    }
}
