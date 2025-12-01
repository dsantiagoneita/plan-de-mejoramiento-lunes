package com.tattoostudio.sistemacitas.controller;

import com.tattoostudio.sistemacitas.model.Usuario;
import com.tattoostudio.sistemacitas.service.UsuarioService;
import com.tattoostudio.sistemacitas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public String listUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioService.findAll());
        return "usuario/list";
    }

    @GetMapping("/new")
    public String createUsuarioForm(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuario/form";
    }

    @PostMapping
    public String saveUsuario(@ModelAttribute Usuario usuario, Model model, RedirectAttributes redirectAttributes) {
        // Validar nombre
        if (usuario.getNombre() == null || usuario.getNombre().trim().isEmpty()) {
            model.addAttribute("error", "El nombre es requerido");
            model.addAttribute("usuario", usuario);
            return "usuario/form";
        }

        // Validar email
        if (usuario.getEmail() == null || usuario.getEmail().trim().isEmpty()) {
            model.addAttribute("error", "El email es requerido");
            model.addAttribute("usuario", usuario);
            return "usuario/form";
        }

        // Validar formato de email
        if (!usuario.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            model.addAttribute("error", "El formato del email no es válido");
            model.addAttribute("usuario", usuario);
            return "usuario/form";
        }

        // Validar email único (solo si es nuevo usuario o si cambió el email)
        Usuario existente = usuarioRepository.findByEmail(usuario.getEmail());
        if (existente != null && !existente.getId().equals(usuario.getId())) {
            model.addAttribute("error", "El email '" + usuario.getEmail() + "' ya está registrado");
            model.addAttribute("usuario", usuario);
            return "usuario/form";
        }

        // Validar contraseña para nuevo usuario
        if (usuario.getId() == null && (usuario.getPassword() == null || usuario.getPassword().trim().isEmpty())) {
            model.addAttribute("error", "La contraseña es requerida para nuevos usuarios");
            model.addAttribute("usuario", usuario);
            return "usuario/form";
        }

        // Si es nuevo usuario, encriptar contraseña
        if (usuario.getId() == null) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        } else {
            // Si está editando, mantener la contraseña anterior si no se proporciona una nueva
            Usuario usuarioActual = usuarioService.findById(usuario.getId()).orElse(null);
            if (usuarioActual != null) {
                if (usuario.getPassword() == null || usuario.getPassword().trim().isEmpty()) {
                    usuario.setPassword(usuarioActual.getPassword());
                } else {
                    usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
                }
            }
        }

        usuarioService.save(usuario);
        redirectAttributes.addFlashAttribute("success", "Usuario guardado exitosamente");
        return "redirect:/usuarios";
    }

    @GetMapping("/edit/{id}")
    public String editUsuarioForm(@PathVariable Integer id, Model model) {
        Usuario usuario = usuarioService.findById(id).orElse(null);
        if (usuario == null) {
            return "redirect:/usuarios";
        }
        // Limpiar contraseña para que no se muestre
        usuario.setPassword("");
        model.addAttribute("usuario", usuario);
        return "usuario/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteUsuario(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            usuarioService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Usuario eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar el usuario porque tiene datos asociados (citas o profesional)");
        }
        return "redirect:/usuarios";
    }
}
