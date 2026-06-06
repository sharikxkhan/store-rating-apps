package com.storerating.dto;

public class StoreResponse {
    private Long id;
    private String name;
    private String email;
    private String address;
    private Double averageRating;
    private Integer userRating;
    private Long ownerId;
    private String ownerName;

    public StoreResponse() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Double getAverageRating() { return averageRating; }
    public void setAverageRating(Double averageRating) { this.averageRating = averageRating; }
    public Integer getUserRating() { return userRating; }
    public void setUserRating(Integer userRating) { this.userRating = userRating; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id, ownerId;
        private String name, email, address, ownerName;
        private Double averageRating;
        private Integer userRating;
        public Builder id(Long v) { this.id = v; return this; }
        public Builder name(String v) { this.name = v; return this; }
        public Builder email(String v) { this.email = v; return this; }
        public Builder address(String v) { this.address = v; return this; }
        public Builder averageRating(Double v) { this.averageRating = v; return this; }
        public Builder userRating(Integer v) { this.userRating = v; return this; }
        public Builder ownerId(Long v) { this.ownerId = v; return this; }
        public Builder ownerName(String v) { this.ownerName = v; return this; }
        public StoreResponse build() {
            StoreResponse r = new StoreResponse();
            r.id = id; r.name = name; r.email = email; r.address = address;
            r.averageRating = averageRating; r.userRating = userRating;
            r.ownerId = ownerId; r.ownerName = ownerName;
            return r;
        }
    }
}
