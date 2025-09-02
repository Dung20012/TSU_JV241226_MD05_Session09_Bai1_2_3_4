package com.example.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rooms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomName;   // Tên phòng
    private String type;       // Loại phòng (VIP, Standard,...)
    private Double price;      // Giá phòng

    @OneToOne(mappedBy = "room", cascade = CascadeType.ALL)
    private Reservation reservation; // Thông tin đặt phòng (mặc định null)
}
