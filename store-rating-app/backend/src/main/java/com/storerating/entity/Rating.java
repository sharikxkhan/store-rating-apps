package com.storerating.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "ratings", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "store_id"})
})
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(1) @Max(5)
    @Column(nullable = false)
    private Integer value;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    public Rating() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getValue() { return value; }
    public void setValue(Integer value) { this.value = value; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }

    public static RatingBuilder builder() { return new RatingBuilder(); }

    public static class RatingBuilder {
        private Integer value;
        private User user;
        private Store store;

        public RatingBuilder value(Integer value) { this.value = value; return this; }
        public RatingBuilder user(User user) { this.user = user; return this; }
        public RatingBuilder store(Store store) { this.store = store; return this; }

        public Rating build() {
            Rating r = new Rating();
            r.value = value; r.user = user; r.store = store;
            return r;
        }
    }
}
