package com.example.dto.response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CustomerLoginResponse {
    private String email;
    private String accessToken;
}
