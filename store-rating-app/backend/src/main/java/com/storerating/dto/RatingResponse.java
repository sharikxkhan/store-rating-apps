package com.storerating.dto;

public class RatingResponse {
    private Long id;
    private Integer value;
    private Long storeId;
    private String storeName;
    private Long userId;
    private String userName;
    private String userEmail;

    public RatingResponse() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getValue() { return value; }
    public void setValue(Integer value) { this.value = value; }
    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }
    public String getStoreName() { return storeName; }
    public void setStoreName(String storeName) { this.storeName = storeName; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id, storeId, userId;
        private Integer value;
        private String storeName, userName, userEmail;
        public Builder id(Long v) { this.id = v; return this; }
        public Builder value(Integer v) { this.value = v; return this; }
        public Builder storeId(Long v) { this.storeId = v; return this; }
        public Builder storeName(String v) { this.storeName = v; return this; }
        public Builder userId(Long v) { this.userId = v; return this; }
        public Builder userName(String v) { this.userName = v; return this; }
        public Builder userEmail(String v) { this.userEmail = v; return this; }
        public RatingResponse build() {
            RatingResponse r = new RatingResponse();
            r.id = id; r.value = value; r.storeId = storeId;
            r.storeName = storeName; r.userId = userId;
            r.userName = userName; r.userEmail = userEmail;
            return r;
        }
    }
}
