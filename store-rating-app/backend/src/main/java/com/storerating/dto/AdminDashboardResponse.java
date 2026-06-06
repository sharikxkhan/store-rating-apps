package com.storerating.dto;

public class AdminDashboardResponse {
    private long totalUsers;
    private long totalStores;
    private long totalRatings;

    public AdminDashboardResponse() {}
    public long getTotalUsers() { return totalUsers; }
    public void setTotalUsers(long totalUsers) { this.totalUsers = totalUsers; }
    public long getTotalStores() { return totalStores; }
    public void setTotalStores(long totalStores) { this.totalStores = totalStores; }
    public long getTotalRatings() { return totalRatings; }
    public void setTotalRatings(long totalRatings) { this.totalRatings = totalRatings; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private long totalUsers, totalStores, totalRatings;
        public Builder totalUsers(long v) { this.totalUsers = v; return this; }
        public Builder totalStores(long v) { this.totalStores = v; return this; }
        public Builder totalRatings(long v) { this.totalRatings = v; return this; }
        public AdminDashboardResponse build() {
            AdminDashboardResponse r = new AdminDashboardResponse();
            r.totalUsers = totalUsers; r.totalStores = totalStores;
            r.totalRatings = totalRatings;
            return r;
        }
    }
}
