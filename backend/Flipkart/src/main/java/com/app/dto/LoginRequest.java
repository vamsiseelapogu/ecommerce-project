package com.app.dto;

import lombok.Data;

/**
 * DTO for login request payload.
 */
@Data
public class LoginRequest {
    private String username;
    private String password;
}
