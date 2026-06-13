package com.veterinaria.controllers;

import com.veterinaria.services.MascotaService;
import com.veterinaria.services.RazaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private MascotaService mascotaService;

    @Autowired
    private RazaService razaService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalMascotas", mascotaService.contarTotal());
        model.addAttribute("totalRazas", razaService.contarTotal());
        model.addAttribute("mascotas", mascotaService.listarTodas());
        return "dashboard";
    }
}
