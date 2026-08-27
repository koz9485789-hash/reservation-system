package com.example.reservation_portportfolio.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.reservation_portportfolio.entity.Program;
public interface ProgramRepsoitory extends JpaRepository<Program, Long> {
}
