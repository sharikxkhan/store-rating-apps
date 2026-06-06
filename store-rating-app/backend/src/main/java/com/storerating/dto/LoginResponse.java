package com.storerating.dto;

public class LoginResponse {
    private String token;
    private String role;
    private Long userId;
    private String name;
    private String email;

    public LoginResponse() {}
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private String token, role, name, email;
        private Long userId;
        public Builder token(String v) { this.token = v; return this; }
        public Builder role(String v) { this.role = v; return this; }
        public Builder userId(Long v) { this.userId = v; return this; }
        public Builder name(String v) { this.name = v; return this; }
        public Builder email(String v) { this.email = v; return this; }
        public LoginResponse build() {
            LoginResponse r = new LoginResponse();
            r.token = token; r.role = role; r.userId = userId;
            r.name = name; r.email = email;
            return r;
        }
    }
}
