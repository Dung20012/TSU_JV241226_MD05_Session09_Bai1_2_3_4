package com.example.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class RoomServiceDTO {
    private String name;
    private Double price;
}
