package com.tattoostudio.sistemacitas.controller;

import com.tattoostudio.sistemacitas.model.Cita;
import com.tattoostudio.sistemacitas.service.CitaService;
import com.tattoostudio.sistemacitas.service.ProfesionalService;
import com.tattoostudio.sistemacitas.service.ServicioService;
import com.tattoostudio.sistemacitas.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ProfesionalService profesionalService;

    @Autowired
    private ServicioService servicioService;

    @GetMapping
    public String listCitas(Model model) {
        model.addAttribute("citas", citaService.findAll());
        return "cita/list";
    }

    @GetMapping("/new")
    public String createCitaForm(Model model) {
        model.addAttribute("cita", new Cita());
        model.addAttribute("usuarios", usuarioService.findAll());
        model.addAttribute("profesionales", profesionalService.findAll());
        model.addAttribute("servicios", servicioService.findAll());
        return "cita/form";
    }

    @PostMapping
    public String saveCita(@ModelAttribute Cita cita, Model model, RedirectAttributes redirectAttributes) {
        // Validar fecha y hora
        if (cita.getFechaHora() == null) {
            model.addAttribute("error", "La fecha y hora son requeridas");
            model.addAttribute("cita", cita);
            model.addAttribute("usuarios", usuarioService.findAll());
            model.addAttribute("profesionales", profesionalService.findAll());
            model.addAttribute("servicios", servicioService.findAll());
            return "cita/form";
        }

        // Validar cliente
        if (cita.getUsuario() == null || cita.getUsuario().getId() == null) {
            model.addAttribute("error", "Debe seleccionar un cliente");
            model.addAttribute("cita", cita);
            model.addAttribute("usuarios", usuarioService.findAll());
            model.addAttribute("profesionales", profesionalService.findAll());
            model.addAttribute("servicios", servicioService.findAll());
            return "cita/form";
        }

        // Validar profesional
        if (cita.getProfesional() == null || cita.getProfesional().getId() == null) {
            model.addAttribute("error", "Debe seleccionar un profesional");
            model.addAttribute("cita", cita);
            model.addAttribute("usuarios", usuarioService.findAll());
            model.addAttribute("profesionales", profesionalService.findAll());
            model.addAttribute("servicios", servicioService.findAll());
            return "cita/form";
        }

        // Validar servicio
        if (cita.getServicio() == null || cita.getServicio().getId() == null) {
            model.addAttribute("error", "Debe seleccionar un servicio");
            model.addAttribute("cita", cita);
            model.addAttribute("usuarios", usuarioService.findAll());
            model.addAttribute("profesionales", profesionalService.findAll());
            model.addAttribute("servicios", servicioService.findAll());
            return "cita/form";
        }

        // Si no tiene estado, asignar "Pendiente" por defecto
        if (cita.getEstado() == null || cita.getEstado().isEmpty()) {
            cita.setEstado("Pendiente");
        }

        citaService.save(cita);
        redirectAttributes.addFlashAttribute("success", "Cita guardada exitosamente");
        return "redirect:/citas";
    }

    @GetMapping("/edit/{id}")
    public String editCitaForm(@PathVariable Integer id, Model model) {
        Cita cita = citaService.findById(id).orElse(null);
        if (cita == null) {
            return "redirect:/citas";
        }
        model.addAttribute("cita", cita);
        model.addAttribute("usuarios", usuarioService.findAll());
        model.addAttribute("profesionales", profesionalService.findAll());
        model.addAttribute("servicios", servicioService.findAll());
        return "cita/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCita(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            citaService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Cita eliminada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar la cita");
        }
        return "redirect:/citas";
    }
}
