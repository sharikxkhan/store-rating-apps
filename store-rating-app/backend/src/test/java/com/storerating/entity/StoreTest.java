package com.storerating.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Store Entity Tests")
class StoreTest {

    private Store store;
    private User owner;

    @BeforeEach
    void setUp() {
        store = new Store();
        owner = new User();
        owner.setId(1L);
        owner.setName("Store Owner");
        owner.setEmail("owner@example.com");
    }

    @Test
    @DisplayName("Should create store with default constructor")
    void testStoreDefaultConstructor() {
        Store newStore = new Store();
        assertNotNull(newStore);
    }

    @Test
    @DisplayName("Should set and get store ID")
    void testStoreSetGetId() {
        store.setId(1L);
        assertEquals(1L, store.getId());
    }

    @Test
    @DisplayName("Should set and get store name")
    void testStoreSetGetName() {
        store.setName("Test Store");
        assertEquals("Test Store", store.getName());
    }

    @Test
    @DisplayName("Should set and get store email")
    void testStoreSetGetEmail() {
        store.setEmail("store@example.com");
        assertEquals("store@example.com", store.getEmail());
    }

    @Test
    @DisplayName("Should set and get store address")
    void testStoreSetGetAddress() {
        store.setAddress("123 Store Street");
        assertEquals("123 Store Street", store.getAddress());
    }

    @Test
    @DisplayName("Should set and get store owner")
    void testStoreSetGetOwner() {
        store.setOwner(owner);
        assertEquals(owner, store.getOwner());
        assertEquals("Store Owner", store.getOwner().getName());
    }

    @Test
    @DisplayName("Should initialize ratings list")
    void testStoreRatingsList() {
        List<Rating> ratings = new ArrayList<>();
        store.setRatings(ratings);
        assertNotNull(store.getRatings());
        assertTrue(store.getRatings().isEmpty());
    }

    @Test
    @DisplayName("Should handle multiple ratings")
    void testStoreMultipleRatings() {
        List<Rating> ratings = new ArrayList<>();
        Rating rating1 = new Rating();
        rating1.setId(1L);
        Rating rating2 = new Rating();
        rating2.setId(2L);
        ratings.add(rating1);
        ratings.add(rating2);

        store.setRatings(ratings);
        assertEquals(2, store.getRatings().size());
    }

    @Test
    @DisplayName("Should set all store properties")
    void testStoreWithAllProperties() {
        store.setId(1L);
        store.setName("Full Store");
        store.setEmail("fullstore@example.com");
        store.setAddress("456 Full Store Ave");
        store.setOwner(owner);
        store.setRatings(new ArrayList<>());

        assertEquals(1L, store.getId());
        assertEquals("Full Store", store.getName());
        assertEquals("fullstore@example.com", store.getEmail());
        assertEquals("456 Full Store Ave", store.getAddress());
        assertEquals(owner, store.getOwner());
        assertNotNull(store.getRatings());
    }

    @Test
    @DisplayName("Should build store using builder pattern")
    void testStoreBuilderPattern() {
        Store builtStore = Store.builder()
                .name("Builder Store")
                .email("builder@example.com")
                .address("789 Builder Lane")
                .owner(owner)
                .build();

        assertNotNull(builtStore);
        assertEquals("Builder Store", builtStore.getName());
        assertEquals("builder@example.com", builtStore.getEmail());
        assertEquals("789 Builder Lane", builtStore.getAddress());
        assertEquals(owner, builtStore.getOwner());
    }
}
