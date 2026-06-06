package com.storerating.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "stores")
public class Store {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 4, max = 60)
    @Column(nullable = false, length = 60)
    private String name;

    @NotBlank
    @Email
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NotBlank
    @Size(max = 400)
    @Column(nullable = false, length = 400)
    private String address;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "owner_id")
    private User owner;

    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Rating> ratings;

    public Store() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public User getOwner() { return owner; }
    public void setOwner(User owner) { this.owner = owner; }

    public List<Rating> getRatings() { return ratings; }
    public void setRatings(List<Rating> ratings) { this.ratings = ratings; }

    public static StoreBuilder builder() { return new StoreBuilder(); }

    public static class StoreBuilder {
        private String name, email, address;
        private User owner;

        public StoreBuilder name(String name) { this.name = name; return this; }
        public StoreBuilder email(String email) { this.email = email; return this; }
        public StoreBuilder address(String address) { this.address = address; return this; }
        public StoreBuilder owner(User owner) { this.owner = owner; return this; }

        public Store build() {
            Store s = new Store();
            s.name = name; s.email = email;
            s.address = address; s.owner = owner;
            return s;
        }
    }
}
