package com.veterinaria.controllers;

import com.veterinaria.entities.Mascota;
import com.veterinaria.services.MascotaService;
import com.veterinaria.services.RazaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/mascotas")
public class MascotaController {

    @Autowired
    private MascotaService mascotaService;

    @Autowired
    private RazaService razaService;

    /** Listado de mascotas */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("mascotas", mascotaService.listarTodas());
        model.addAttribute("razas", razaService.listarTodas());
        model.addAttribute("mascota", new Mascota());
        return "mascotas/lista";
    }

    /** Crear mascota (POST desde modal via fetch/jQuery) */
    @PostMapping("/crear")
    @ResponseBody
    public ResponseEntity<?> crear(@Valid @RequestBody Mascota mascota,
                                   BindingResult result) {
        if (result.hasErrors()) {
            String errores = result.getAllErrors().stream()
                .map(e -> e.getDefaultMessage())
                .reduce("", (a, b) -> a + " | " + b);
            return ResponseEntity.badRequest().body(Map.of("error", errores));
        }
        Mascota guardada = mascotaService.guardar(mascota);
        return ResponseEntity.ok(Map.of("id", guardada.getId(), "nombre", guardada.getNombre()));
    }

    /** Obtener mascota por ID (para modal de edición via fetch) */
    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        return mascotaService.buscarPorId(id)
            .map(m -> ResponseEntity.ok((Object) m))
            .orElse(ResponseEntity.notFound().build());
    }

    /** Actualizar mascota */
    @PutMapping("/{id}")
    @ResponseBody
    public ResponseEntity<?> actualizar(@PathVariable Long id,
                                        @Valid @RequestBody Mascota mascota,
                                        BindingResult result) {
        if (result.hasErrors()) {
            String errores = result.getAllErrors().stream()
                .map(e -> e.getDefaultMessage())
                .reduce("", (a, b) -> a + " | " + b);
            return ResponseEntity.badRequest().body(Map.of("error", errores));
        }
        Optional<Mascota> existente = mascotaService.buscarPorId(id);
        if (existente.isEmpty()) return ResponseEntity.notFound().build();

        mascota.setId(id);
        mascotaService.guardar(mascota);
        return ResponseEntity.ok(Map.of("mensaje", "Mascota actualizada correctamente"));
    }

    /** Eliminar mascota */
    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (mascotaService.buscarPorId(id).isEmpty())
            return ResponseEntity.notFound().build();
        mascotaService.eliminar(id);
        return ResponseEntity.ok(Map.of("mensaje", "Mascota eliminada correctamente"));
    }
}
