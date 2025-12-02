package com.example.reservasalas.service;

import com.example.reservasalas.model.Sala;
import com.example.reservasalas.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaService {
    @Autowired
    private SalaRepository salaRepository;

    public List<Sala> getAllSalas() {
        return salaRepository.findAll();
    }

    public Sala createSala(Sala sala) {
        return salaRepository.save(sala);
    }

    public Sala updateSala(Long id, Sala sala) {
        Sala existing = salaRepository.findById(id).orElseThrow(() -> new RuntimeException("Sala no encontrada"));
        existing.setNombre(sala.getNombre());
        return salaRepository.save(existing);
    }

    public void deleteSala(Long id) {
        salaRepository.deleteById(id);
    }
}