package com.storerating.dto;

import com.storerating.entity.User;

public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String address;
    private User.Role role;
    private Double storeRating;

    public UserResponse() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public User.Role getRole() { return role; }
    public void setRole(User.Role role) { this.role = role; }
    public Double getStoreRating() { return storeRating; }
    public void setStoreRating(Double storeRating) { this.storeRating = storeRating; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private String name, email, address;
        private User.Role role; private Double storeRating;
        public Builder id(Long v) { this.id = v; return this; }
        public Builder name(String v) { this.name = v; return this; }
        public Builder email(String v) { this.email = v; return this; }
        public Builder address(String v) { this.address = v; return this; }
        public Builder role(User.Role v) { this.role = v; return this; }
        public Builder storeRating(Double v) { this.storeRating = v; return this; }
        public UserResponse build() {
            UserResponse r = new UserResponse();
            r.id = id; r.name = name; r.email = email;
            r.address = address; r.role = role; r.storeRating = storeRating;
            return r;
        }
    }
}
