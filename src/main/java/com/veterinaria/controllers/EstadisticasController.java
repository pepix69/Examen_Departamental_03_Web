package com.veterinaria.controllers;

import com.veterinaria.services.MascotaService;
import com.veterinaria.services.RazaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@Controller
@RequestMapping("/estadisticas")
public class EstadisticasController {

    @Autowired
    private MascotaService mascotaService;

    @Autowired
    private RazaService razaService;

    @GetMapping
    public String estadisticas(Model model) {
        Map<String, Long> porRaza = mascotaService.mascotasPorRaza();
        Map<String, Long> porEdad = mascotaService.distribucionEdades();

        model.addAttribute("totalMascotas",  mascotaService.contarTotal());
        model.addAttribute("totalRazas",     razaService.contarTotal());
        model.addAttribute("porRaza",        porRaza);
        model.addAttribute("porEdad",        porEdad);

        // JSON para Chart.js
        model.addAttribute("razaLabels",  toJsonArray(porRaza.keySet().toArray(new String[0])));
        model.addAttribute("razaData",    toJsonNumArray(porRaza.values().toArray(new Long[0])));
        model.addAttribute("edadLabels",  toJsonArray(porEdad.keySet().toArray(new String[0])));
        model.addAttribute("edadData",    toJsonNumArray(porEdad.values().toArray(new Long[0])));

        return "estadisticas/index";
    }

    private String toJsonArray(String[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append("\"").append(arr[i]).append("\"");
            if (i < arr.length - 1) sb.append(",");
        }
        return sb.append("]").toString();
    }

    private String toJsonNumArray(Long[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(",");
        }
        return sb.append("]").toString();
    }
}
