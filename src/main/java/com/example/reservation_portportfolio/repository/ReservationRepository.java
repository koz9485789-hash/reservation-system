package com.example.reservation_portportfolio.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import  com.example.reservation_portportfolio.entity.Reservation;
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
