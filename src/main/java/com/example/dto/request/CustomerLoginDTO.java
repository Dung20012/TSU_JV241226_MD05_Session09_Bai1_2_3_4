package com.example.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CustomerLoginDTO {
    private String email;
    private String password;
}
