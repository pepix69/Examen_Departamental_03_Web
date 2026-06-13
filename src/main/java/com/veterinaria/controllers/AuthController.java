package com.veterinaria.controllers;

import com.veterinaria.entities.Usuario;
import com.veterinaria.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String logout,
                            Model model) {
        if (error != null)  model.addAttribute("errorMsg", "Email o contraseña incorrectos.");
        if (logout != null) model.addAttribute("logoutMsg", "Sesión cerrada exitosamente.");
        return "auth/login";
    }

    @GetMapping("/registro")
    public String registroPage(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "auth/registro";
    }

    @PostMapping("/registro")
    public String registrar(@Valid @ModelAttribute("usuario") Usuario usuario,
                            BindingResult result,
                            @RequestParam("confirmPassword") String confirmPassword,
                            RedirectAttributes ra,
                            Model model) {

        // Validación de contraseña confirmada
        if (!usuario.getPassword().equals(confirmPassword)) {
            model.addAttribute("errorMsg", "Las contraseñas no coinciden.");
            return "auth/registro";
        }

        if (result.hasErrors()) {
            return "auth/registro";
        }

        try {
            usuarioService.registrar(usuario);
            ra.addFlashAttribute("successMsg", "Cuenta creada exitosamente. Inicia sesión.");
            return "redirect:/auth/login";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsg", e.getMessage());
            return "auth/registro";
        }
    }
}
