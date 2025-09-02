package com.example.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "room_services")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomServiceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;   // Tên dịch vụ (Massage, Giặt ủi, Ăn sáng,...)
    private Double price;  // Giá dịch vụ
}
