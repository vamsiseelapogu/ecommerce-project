package com.app.dto;

import lombok.Data;

/**
 * DTO for updating user profile information.
 */
@Data
public class UpdateProfileRequest {
    private String fullName;
    private String phone;
    private String address;
    private String email;
}
