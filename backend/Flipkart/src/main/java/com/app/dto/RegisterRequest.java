package com.app.dto;

import lombok.Data;

/**
 * DTO for user registration request payload.
 */
@Data
public class RegisterRequest {
    private String username;
    private String email;
    private String password;
    private String fullName;
}
