package com.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO for authentication response.
 * Returned after successful login or registration.
 */
@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String username;
    private String role;
    private String email;
}
