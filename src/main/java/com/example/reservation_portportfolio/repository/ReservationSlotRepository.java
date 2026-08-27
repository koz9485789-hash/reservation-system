package com.example.reservation_portportfolio.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.reservation_portportfolio.entity.ReservationSlot;
public interface ReservationSlotRepository extends  JpaRepository<ReservationSlot, Long> {
}
