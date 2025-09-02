package com.example.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CustomerDTO {
    private String name;
    private String email;
    private String password;
    private String phoneNumber;
}
