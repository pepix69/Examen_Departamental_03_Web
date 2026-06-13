package com.veterinaria.controllers;

import com.veterinaria.entities.Raza;
import com.veterinaria.services.RazaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/razas")
public class RazaController {

    @Autowired
    private RazaService razaService;

    /** Listado */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("razas", razaService.listarTodas());
        model.addAttribute("raza", new Raza());
        return "razas/lista";
    }

    /** Crear */
    @PostMapping("/crear")
    @ResponseBody
    public ResponseEntity<?> crear(@Valid @RequestBody Raza raza, BindingResult result) {
        if (result.hasErrors()) {
            String err = result.getAllErrors().stream()
                .map(e -> e.getDefaultMessage()).reduce("", (a, b) -> a + " | " + b);
            return ResponseEntity.badRequest().body(Map.of("error", err));
        }
        Raza guardada = razaService.guardar(raza);
        return ResponseEntity.ok(Map.of("id", guardada.getId(), "nombre", guardada.getNombre()));
    }

    /** Obtener por ID */
    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        return razaService.buscarPorId(id)
            .map(r -> ResponseEntity.ok((Object) r))
            .orElse(ResponseEntity.notFound().build());
    }

    /** Actualizar */
    @PutMapping("/{id}")
    @ResponseBody
    public ResponseEntity<?> actualizar(@PathVariable Long id,
                                        @Valid @RequestBody Raza raza,
                                        BindingResult result) {
        if (result.hasErrors()) {
            String err = result.getAllErrors().stream()
                .map(e -> e.getDefaultMessage()).reduce("", (a, b) -> a + " | " + b);
            return ResponseEntity.badRequest().body(Map.of("error", err));
        }
        Optional<Raza> existente = razaService.buscarPorId(id);
        if (existente.isEmpty()) return ResponseEntity.notFound().build();

        raza.setId(id);
        razaService.guardar(raza);
        return ResponseEntity.ok(Map.of("mensaje", "Raza actualizada correctamente"));
    }

    /** Eliminar */
    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            razaService.eliminar(id);
            return ResponseEntity.ok(Map.of("mensaje", "Raza eliminada correctamente"));
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
