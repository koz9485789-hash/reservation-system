package com.example.reservation_portportfolio.service;
import java.util.List;
import com.example.reservation_portportfolio.entity.Member;
import com.example.reservation_portportfolio.entity.Reservation;
import com.example.reservation_portportfolio.entity.ReservationSlot;
import com.example.reservation_portportfolio.entity.ReservationStatus;
import com.example.reservation_portportfolio.repository.ReservationRepository;
import com.example.reservation_portportfolio.repository.ReservationSlotRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final ReservationSlotRepository reservationSlotRepository;

    public  ReservationService(ReservationRepository reservationRepository, ReservationSlotRepository reservationSlotRepository){
        this.reservationRepository = reservationRepository;
        this.reservationSlotRepository = reservationSlotRepository;
    }


 public Reservation createReservation(Long slotId, Member member) {
     ReservationSlot slot = reservationSlotRepository.findById(slotId)
             .orElseThrow(() -> new IllegalArgumentException("슬롯이 존재하지 않습니다"));
     if (slot.getCurrentCount() >= slot.getProgram().getCapacityPerSlot()){
         throw new  IllegalStateException("정원이 초과되었습니다 ");
     }

     Reservation reservation = new Reservation();
     reservation.setMember(member);
     reservation.setSlot(slot);
     reservation.setStatus(ReservationStatus.PENDING);

    slot.setCurrentCount(slot.getCurrentCount() + 1);
      return reservationRepository.save(reservation);
 }

 public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
 }
 @Transactional
    public Reservation confirmReservation(Long id) {
        Reservation reservation =  reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("예약이 존재하지 않습니다."));

        reservation.setStatus(ReservationStatus.CONFIRMED);

        return reservation;
 }
 @Transactional
    public Reservation cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("예약이 존재하지 않습니다."));

        reservation.setStatus(ReservationStatus.CANCELLED);

        ReservationSlot slot = reservation.getSlot();
        slot.setCurrentCount(slot.getCurrentCount() -1);

        return reservation;
 }

}
