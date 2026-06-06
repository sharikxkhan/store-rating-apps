package com.storerating.dto;

import jakarta.validation.constraints.*;

public class ChangePasswordRequest {
    @NotBlank
    private String oldPassword;
    @NotBlank
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,16}$",
             message = "Password must be 8-16 chars with at least one uppercase and one special character")
    private String newPassword;

    public ChangePasswordRequest() {}
    public String getOldPassword() { return oldPassword; }
    public void setOldPassword(String oldPassword) { this.oldPassword = oldPassword; }
    public String getNewPassword() { return newPassword; }
    public void setNewPassword(String newPassword) { this.newPassword = newPassword; }
}
