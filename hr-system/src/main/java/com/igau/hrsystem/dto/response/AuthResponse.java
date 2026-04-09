package com.igau.hrsystem.dto.response;

import com.igau.hrsystem.model.User;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private Long id;
    private String name;
    private String email;
    private User.Role role;
}
