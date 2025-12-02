package com.example.reservasalas.controllers;

import com.example.reservasalas.model.Reserva;
import com.example.reservasalas.model.Role;
import com.example.reservasalas.model.Sala;
import com.example.reservasalas.model.User;
import com.example.reservasalas.service.ReservaService;
import com.example.reservasalas.service.SalaService;
import com.example.reservasalas.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private SalaService salaService;
    @Autowired
    private UserService userService;

    // GET todas las salas (público, pero protegido)
    @GetMapping("/salas")
    public List<Sala> getAllSalas() {
        return salaService.getAllSalas();
    }

    // POST crear reserva (solo USER o ADMIN)
    @PostMapping("/reservas")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> crearReserva(@Valid @RequestBody Reserva reserva, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());  // User autenticado
        try {
            reservaService.crearReserva(reserva, user);
            return ResponseEntity.status(HttpStatus.CREATED).body("Reserva creada");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET reservas por fecha (admins ven todas, users solo suyas - pero este es por fecha, ajusta si necesitas)
    @GetMapping("/reservas")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public List<Reserva> getReservasPorFecha(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            Authentication authentication) {
        LocalDate queryFecha = (fecha != null) ? fecha : LocalDate.now();
        User user = userService.findByUsername(authentication.getName());
        if (user.getRole() == Role.ADMIN) {
            return reservaService.getReservasPorFecha(queryFecha);
        } else {
            // Para users, filtra por sus reservas en esa fecha (ajusta repo si necesario)
            return reservaService.getReservasByUser(user).stream()
                    .filter(r -> r.getFecha().equals(queryFecha))
                    .toList();
        }
    }

    // GET histórico completo (solo ADMIN)
    @GetMapping("/reservas/historico")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Reserva> getHistorico() {
        return reservaService.getAllReservas();
    }

    // GET histórico personal (solo USER)
    @GetMapping("/reservas/mis-reservas")
    @PreAuthorize("hasRole('USER')")
    public List<Reserva> getMisReservas(Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        return reservaService.getReservasByUser(user);
    }
}