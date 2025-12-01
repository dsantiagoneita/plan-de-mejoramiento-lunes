package com.tattoostudio.sistemacitas.controller;

import com.tattoostudio.sistemacitas.model.Profesional;
import com.tattoostudio.sistemacitas.model.Usuario;
import com.tattoostudio.sistemacitas.service.ProfesionalService;
import com.tattoostudio.sistemacitas.service.UsuarioService;
import com.tattoostudio.sistemacitas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/profesionales")
public class ProfesionalController {

    @Autowired
    private ProfesionalService profesionalService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public String listProfesionales(Model model) {
        model.addAttribute("profesionales", profesionalService.findAll());
        return "profesional/list";
    }

    @GetMapping("/new")
    public String createProfesionalForm(Model model) {
        model.addAttribute("profesional", new Profesional());
        model.addAttribute("nuevoUsuario", new Usuario());
        model.addAttribute("usuarios", usuarioService.findAll());
        return "profesional/form";
    }

    @PostMapping
    public String saveProfesional(
            @ModelAttribute Profesional profesional,
            @RequestParam(required = false) String crearNuevoUsuario,
            @RequestParam(required = false) String nuevoNombre,
            @RequestParam(required = false) String nuevoEmail,
            @RequestParam(required = false) String nuevoPassword,
            @RequestParam(required = false) String nuevoTelefono,
            Model model,
            RedirectAttributes redirectAttributes) {
        
        // Si se marca la opción de crear nuevo usuario
        if ("true".equals(crearNuevoUsuario) && nuevoEmail != null && !nuevoEmail.isEmpty()) {
            // Validar que el email no exista
            if (usuarioRepository.findByEmail(nuevoEmail) != null) {
                model.addAttribute("error", "El email '" + nuevoEmail + "' ya está registrado");
                model.addAttribute("profesional", profesional);
                model.addAttribute("usuarios", usuarioService.findAll());
                return "profesional/form";
            }
            
            // Validar campos requeridos
            if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
                model.addAttribute("error", "El nombre del usuario es requerido");
                model.addAttribute("profesional", profesional);
                model.addAttribute("usuarios", usuarioService.findAll());
                return "profesional/form";
            }
            
            if (nuevoPassword == null || nuevoPassword.trim().isEmpty()) {
                model.addAttribute("error", "La contraseña del usuario es requerida");
                model.addAttribute("profesional", profesional);
                model.addAttribute("usuarios", usuarioService.findAll());
                return "profesional/form";
            }
            
            Usuario nuevoUsuario = new Usuario();
            nuevoUsuario.setNombre(nuevoNombre);
            nuevoUsuario.setEmail(nuevoEmail);
            nuevoUsuario.setPassword(nuevoPassword);
            nuevoUsuario.setTelefono(nuevoTelefono);
            
            // Registrar el usuario (esto encriptará la contraseña y asignará ROLE_USER)
            Usuario usuarioGuardado = usuarioService.register(nuevoUsuario);
            profesional.setUsuario(usuarioGuardado);
        } else {
            // Validar que se haya seleccionado un usuario
            if (profesional.getUsuario() == null || profesional.getUsuario().getId() == null) {
                model.addAttribute("error", "Debe seleccionar un usuario o crear uno nuevo");
                model.addAttribute("profesional", profesional);
                model.addAttribute("usuarios", usuarioService.findAll());
                return "profesional/form";
            }
            
            // Verificar si el usuario ya está asignado a otro profesional
            if (profesionalService.isUsuarioAsignado(profesional.getUsuario().getId(), profesional.getId())) {
                model.addAttribute("error", "El usuario seleccionado ya está asignado a otro profesional");
                model.addAttribute("profesional", profesional);
                model.addAttribute("usuarios", usuarioService.findAll());
                return "profesional/form";
            }
        }
        
        // Validar especialidad
        if (profesional.getEspecialidad() == null || profesional.getEspecialidad().trim().isEmpty()) {
            model.addAttribute("error", "La especialidad es requerida");
            model.addAttribute("profesional", profesional);
            model.addAttribute("usuarios", usuarioService.findAll());
            return "profesional/form";
        }
        
        profesionalService.save(profesional);
        redirectAttributes.addFlashAttribute("success", "Profesional guardado exitosamente");
        return "redirect:/profesionales";
    }

    @GetMapping("/edit/{id}")
    public String editProfesionalForm(@PathVariable Integer id, Model model) {
        Profesional profesional = profesionalService.findById(id).orElse(null);
        if (profesional == null) {
            return "redirect:/profesionales";
        }
        model.addAttribute("profesional", profesional);
        model.addAttribute("usuarios", usuarioService.findAll());
        return "profesional/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteProfesional(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            profesionalService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Profesional eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar el profesional porque tiene citas asociadas");
        }
        return "redirect:/profesionales";
    }
}
