package com.storerating.dto;

import com.storerating.entity.User;
import jakarta.validation.constraints.*;

public class CreateUserRequest {
    @NotBlank @Size(min = 4, max = 60)
    private String name;
    @NotBlank @Email
    private String email;
    @NotBlank @Size(max = 400)
    private String address;
    @NotBlank
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,16}$")
    private String password;
    @NotNull
    private User.Role role;

    public CreateUserRequest() {}
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public User.Role getRole() { return role; }
    public void setRole(User.Role role) { this.role = role; }
}
