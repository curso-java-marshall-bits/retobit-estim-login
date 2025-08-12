package dev.marshallBits.estim.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@Builder
public class LoginResponseDTO {
    // token, username, email y id
    private String token;
    private String username;
    private String email;
    private long id;
}
