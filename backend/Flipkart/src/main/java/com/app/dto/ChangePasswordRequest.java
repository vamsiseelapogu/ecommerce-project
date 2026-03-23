package com.app.dto;

import lombok.Data;

/**
 * DTO for changing user password.
 * Requires the current password for verification before updating.
 */
@Data
public class ChangePasswordRequest {
    private String currentPassword;
    private String newPassword;
}
