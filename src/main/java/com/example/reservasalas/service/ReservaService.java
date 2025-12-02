package com.example.reservasalas.service;

import com.example.reservasalas.model.Reserva;
import com.example.reservasalas.model.User;
import com.example.reservasalas.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    public void crearReserva(Reserva reserva, User user) throws Exception {
        reserva.setUser(user);  // Asocia al user autenticado
        List<Reserva> overlapping = reservaRepository.findOverlapping(
                reserva.getSala(), reserva.getFecha(), reserva.getHoraInicio(), reserva.getHoraFin()
        );
        if (!overlapping.isEmpty()) {
            throw new Exception("Ya existe una reserva en ese rango horario para el aula.");
        }
        if (reserva.getHoraInicio().isAfter(reserva.getHoraFin())) {
            throw new Exception("Hora de inicio debe ser antes de la hora fin.");
        }
        reservaRepository.save(reserva);
    }

    public List<Reserva> getReservasPorFecha(LocalDate fecha) {
        return reservaRepository.findByFecha(fecha);
    }

    public List<Reserva> getAllReservas() {
        return reservaRepository.findAll();
    }

    public List<Reserva> getReservasByUser(User user) {
        return reservaRepository.findByUser(user);
    }
}