package com.example.reservation_portportfolio.controller;

import org.springframework.http.HttpStatus;
import com.example.reservation_portportfolio.entity.Member;
import com.example.reservation_portportfolio.repository.MemberRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.reservation_portportfolio.entity.Reservation;
import  com.example.reservation_portportfolio.service.ReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
    private final ReservationService reservationService;
    private final MemberRepository memberRepository;

    public ReservationController(ReservationService reservationService, MemberRepository memberRepository){
        this.memberRepository = memberRepository;
        this.reservationService = reservationService;
    }
    @PostMapping
    public Reservation create(@RequestParam Long slotId, @RequestParam Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() ->new IllegalArgumentException("회원이 존재하지 않습니다"));
        return reservationService.createReservation(slotId, member);
    }
    @GetMapping
    public List<Reservation> getAll() {
        return reservationService.getAllReservations();
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleIllegalState(IllegalStateException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
    @PatchMapping("/{id}/confirm")
        public Reservation confirm(@PathVariable Long id) {
        return reservationService.confirmReservation(id);
    }
    @PatchMapping("/{id}/cancel")
        public Reservation cancel(@PathVariable Long id){
        return  reservationService.cancelReservation(id);
    }
}
