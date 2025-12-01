package com.tattoostudio.sistemacitas.controller;

import com.tattoostudio.sistemacitas.model.Servicio;
import com.tattoostudio.sistemacitas.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/servicios")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    @GetMapping
    public String listServicios(Model model) {
        model.addAttribute("servicios", servicioService.findAll());
        return "servicio/list";
    }

    @GetMapping("/new")
    public String createServicioForm(Model model) {
        model.addAttribute("servicio", new Servicio());
        return "servicio/form";
    }

    @PostMapping
    public String saveServicio(@ModelAttribute Servicio servicio, Model model, RedirectAttributes redirectAttributes) {
        // Validar nombre
        if (servicio.getNombre() == null || servicio.getNombre().trim().isEmpty()) {
            model.addAttribute("error", "El nombre del servicio es requerido");
            model.addAttribute("servicio", servicio);
            return "servicio/form";
        }

        // Validar precio
        if (servicio.getPrecio() == null || servicio.getPrecio() <= 0) {
            model.addAttribute("error", "El precio debe ser mayor a 0");
            model.addAttribute("servicio", servicio);
            return "servicio/form";
        }

        servicioService.save(servicio);
        redirectAttributes.addFlashAttribute("success", "Servicio guardado exitosamente");
        return "redirect:/servicios";
    }

    @GetMapping("/edit/{id}")
    public String editServicioForm(@PathVariable Integer id, Model model) {
        Servicio servicio = servicioService.findById(id).orElse(null);
        if (servicio == null) {
            return "redirect:/servicios";
        }
        model.addAttribute("servicio", servicio);
        return "servicio/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteServicio(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            servicioService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Servicio eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar el servicio porque tiene citas asociadas");
        }
        return "redirect:/servicios";
    }
}
