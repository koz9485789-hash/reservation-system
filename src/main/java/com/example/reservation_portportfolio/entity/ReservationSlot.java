package com.example.reservation_portportfolio.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "reservation_slots")
@Getter
@Setter
@NoArgsConstructor
public class ReservationSlot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "program_id")
    private Program program;

    @Column()
    private LocalDate date;

    @Column()
    private LocalTime startTime;
    // 자바에 default 옵션은 없다 그리고 아무것도 안쓰면 int 0이됨
    @Column(nullable = false)
    private int currentCount;
}
