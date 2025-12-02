package com.example.reservasalas.repository;

import com.example.reservasalas.model.Reserva;
import com.example.reservasalas.model.Sala;
import com.example.reservasalas.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByFecha(LocalDate fecha);

    @Query("SELECT r FROM Reserva r WHERE r.sala = :sala AND r.fecha = :fecha " +
            "AND ((r.horaInicio < :horaFin AND r.horaFin > :horaInicio))")
    List<Reserva> findOverlapping(Sala sala, LocalDate fecha, java.time.LocalTime horaInicio, java.time.LocalTime horaFin);

    List<Reserva> findByUser(User user);  // Para historial personal
}