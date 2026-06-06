package com.storerating.dto;

import jakarta.validation.constraints.*;

public class CreateStoreRequest {
    @NotBlank @Size(min = 4, max = 60)
    private String name;
    @NotBlank @Email
    private String email;
    @NotBlank @Size(max = 400)
    private String address;
    private Long ownerId;

    public CreateStoreRequest() {}
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
}
