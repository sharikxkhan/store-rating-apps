package com.storerating.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Rating Entity Tests")
class RatingTest {

    private Rating rating;
    private User rater;
    private Store store;

    @BeforeEach
    void setUp() {
        rating = new Rating();
        rater = new User();
        rater.setId(1L);
        rater.setName("Rater User");
        rater.setEmail("rater@example.com");

        store = new Store();
        store.setId(1L);
        store.setName("Test Store");
        store.setEmail("store@example.com");
        store.setAddress("123 Store Address");
    }

    @Test
    @DisplayName("Should create rating with default constructor")
    void testRatingDefaultConstructor() {
        Rating newRating = new Rating();
        assertNotNull(newRating);
    }

    @Test
    @DisplayName("Should set and get rating ID")
    void testRatingSetGetId() {
        rating.setId(1L);
        assertEquals(1L, rating.getId());
    }

    @Test
    @DisplayName("Should set and get rating value")
    void testRatingSetGetValue() {
        rating.setValue(5);
        assertEquals(5, rating.getValue());
    }

    @Test
    @DisplayName("Should set and get rating user")
    void testRatingSetGetUser() {
        rating.setUser(rater);
        assertEquals(rater, rating.getUser());
    }

    @Test
    @DisplayName("Should set and get rating store")
    void testRatingSetGetStore() {
        rating.setStore(store);
        assertEquals(store, rating.getStore());
    }

    @Test
    @DisplayName("Should handle various rating values between 1 and 5")
    void testRatingWithDifferentValues() {
        for (int value = 1; value <= 5; value++) {
            rating.setValue(value);
            assertEquals(value, rating.getValue());
        }
    }

    @Test
    @DisplayName("Should handle null rating value")
    void testRatingWithNullValue() {
        rating.setValue(null);
        assertNull(rating.getValue());
    }

    @Test
    @DisplayName("Should initialize rating with builder pattern")
    void testRatingBuilderPattern() {
        Rating builtRating = Rating.builder()
                .value(4)
                .user(rater)
                .store(store)
                .build();

        assertNotNull(builtRating);
        assertEquals(4, builtRating.getValue());
        assertEquals(rater, builtRating.getUser());
        assertEquals(store, builtRating.getStore());
    }

    @Test
    @DisplayName("Should initialize rating with all properties")
    void testRatingWithAllProperties() {
        rating.setId(1L);
        rating.setValue(4);
        rating.setUser(rater);
        rating.setStore(store);

        assertEquals(1L, rating.getId());
        assertEquals(4, rating.getValue());
        assertEquals(rater, rating.getUser());
        assertEquals(store, rating.getStore());
    }
}
