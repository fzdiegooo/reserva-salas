package com.example.reservasalas;

import com.example.reservasalas.model.Role;
import com.example.reservasalas.model.Sala;
import com.example.reservasalas.model.User;
import com.example.reservasalas.repository.SalaRepository;
import com.example.reservasalas.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class ReservaSalasApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReservaSalasApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(SalaRepository salaRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            salaRepository.save(new Sala("Aula 101"));
            salaRepository.save(new Sala("Aula 102"));

            // Admin inicial (opcional)
            if (userRepository.findByUsername("admin") == null) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ADMIN);
                userRepository.save(admin);
            }

            if (userRepository.findByUsername("user") == null) {
                User admin = new User();
                admin.setUsername("user");
                admin.setPassword(passwordEncoder.encode("user123"));
                admin.setRole(Role.USER);
                userRepository.save(admin);
            }
        };
    }
}