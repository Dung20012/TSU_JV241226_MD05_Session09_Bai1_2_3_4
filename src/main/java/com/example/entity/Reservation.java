package com.example.entity;

import com.example.role.ReservationStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "reservations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Liên kết với Customer (nhiều đặt phòng có thể thuộc 1 customer)
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // Liên kết với Room (1 phòng chỉ có thể có 1 reservation đang active tại 1 thời điểm)
    @OneToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status = ReservationStatus.PENDING; // mặc định
}
