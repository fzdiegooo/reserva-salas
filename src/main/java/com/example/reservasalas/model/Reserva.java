package com.example.reservasalas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@NoArgsConstructor
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @NotNull(message = "Sala es requerida")
    private Sala sala;

    @NotNull(message = "Fecha es requerida")
    private LocalDate fecha;

    @NotNull(message = "Hora inicio es requerida")
    private LocalTime horaInicio;

    @NotNull(message = "Hora fin es requerida")
    private LocalTime horaFin;

    @NotNull(message = "DNI del encargado es requerido")
    private String dniEncargado;

    @NotNull(message = "Nombres del encargado son requeridos")
    private String nombresEncargado;

    @NotNull(message = "Apellidos del encargado son requeridos")
    private String apellidosEncargado;

    private String asistentes;

    @ManyToOne
    private User user;  // Asociado al usuario que crea la reserva
}