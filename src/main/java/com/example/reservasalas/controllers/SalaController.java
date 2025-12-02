package com.example.reservasalas.controllers;

import com.example.reservasalas.model.Sala;
import com.example.reservasalas.service.SalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/salas")
@PreAuthorize("hasRole('ADMIN')")
public class SalaController {

    @Autowired
    private SalaService salaService;

    @PostMapping
    public Sala createSala(@RequestBody Sala sala) {
        return salaService.createSala(sala);
    }

    @PutMapping("/{id}")
    public Sala updateSala(@PathVariable Long id, @RequestBody Sala sala) {
        return salaService.updateSala(id, sala);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSala(@PathVariable Long id) {
        salaService.deleteSala(id);
        return ResponseEntity.ok("Sala eliminada");
    }
}