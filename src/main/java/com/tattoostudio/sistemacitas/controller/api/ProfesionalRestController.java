package com.tattoostudio.sistemacitas.controller.api;

import com.tattoostudio.sistemacitas.model.Profesional;
import com.tattoostudio.sistemacitas.service.ProfesionalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profesionales")
public class ProfesionalRestController {

    @Autowired
    private ProfesionalService profesionalService;

    @GetMapping
    public ResponseEntity<List<Profesional>> getAllProfesionales() {
        return ResponseEntity.ok(profesionalService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profesional> getProfesionalById(@PathVariable Integer id) {
        return profesionalService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Profesional> createProfesional(@RequestBody Profesional profesional) {
        Profesional saved = profesionalService.save(profesional);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profesional> updateProfesional(@PathVariable Integer id, @RequestBody Profesional profesional) {
        return profesionalService.findById(id)
                .map(existing -> {
                    profesional.setId(id);
                    return ResponseEntity.ok(profesionalService.save(profesional));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfesional(@PathVariable Integer id) {
        if (profesionalService.findById(id).isPresent()) {
            profesionalService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
