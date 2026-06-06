package com.storerating.service;

import com.storerating.dto.RatingRequest;
import com.storerating.dto.RatingResponse;
import com.storerating.dto.StoreResponse;
import com.storerating.entity.Rating;
import com.storerating.entity.Store;
import com.storerating.entity.User;
import com.storerating.repository.RatingRepository;
import com.storerating.repository.StoreRepository;
import com.storerating.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("StoreService Tests")
class StoreServiceTest {

    @Mock
    private StoreRepository storeRepository;

    @Mock
    private RatingRepository ratingRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private StoreService storeService;

    private Store testStore;
    private User testOwner;
    private User testUser;

    @BeforeEach
    void setUp() {
        testOwner = new User();
        testOwner.setId(1L);
        testOwner.setName("Store Owner");
        testOwner.setEmail("owner@example.com");
        testOwner.setRole(User.Role.STORE_OWNER);

        testUser = new User();
        testUser.setId(2L);
        testUser.setName("Test User");
        testUser.setEmail("user@example.com");
        testUser.setRole(User.Role.USER);

        testStore = new Store();
        testStore.setId(1L);
        testStore.setName("Test Store");
        testStore.setEmail("store@example.com");
        testStore.setAddress("123 Test Street");
        testStore.setOwner(testOwner);
        testStore.setRatings(new ArrayList<>());
    }

    @Test
    @DisplayName("Should retrieve stores with filters")
    void testGetStores() {
        List<Store> stores = new ArrayList<>();
        stores.add(testStore);

        when(storeRepository.findWithFilters(null, null)).thenReturn(stores);
        when(ratingRepository.findAverageRatingByStore(testStore)).thenReturn(4.5);

        List<StoreResponse> responses = storeService.getStores(null, null, null);

        assertNotNull(responses);
        assertFalse(responses.isEmpty());
        verify(storeRepository, times(1)).findWithFilters(null, null);
    }

    @Test
    @DisplayName("Should filter stores by name")
    void testGetStoresWithNameFilter() {
        List<Store> stores = new ArrayList<>();
        stores.add(testStore);

        when(storeRepository.findWithFilters("Test", null)).thenReturn(stores);
        when(ratingRepository.findAverageRatingByStore(testStore)).thenReturn(4.0);

        List<StoreResponse> responses = storeService.getStores("Test", null, null);

        assertNotNull(responses);
        assertEquals(1, responses.size());
    }

    @Test
    @DisplayName("Should submit rating for store")
    void testSubmitRating() {
        RatingRequest ratingRequest = new RatingRequest();
        ratingRequest.setStoreId(1L);
        ratingRequest.setValue(5);

        Rating rating = new Rating();
        rating.setId(1L);
        rating.setValue(5);
        rating.setUser(testUser);
        rating.setStore(testStore);

        when(userRepository.findById(2L)).thenReturn(Optional.of(testUser));
        when(storeRepository.findById(1L)).thenReturn(Optional.of(testStore));
        when(ratingRepository.findByUserAndStore(testUser, testStore)).thenReturn(Optional.empty());
        when(ratingRepository.save(any(Rating.class))).thenReturn(rating);

        RatingResponse response = storeService.submitRating(2L, ratingRequest);

        assertNotNull(response);
        assertEquals(5, response.getValue());
        verify(ratingRepository, times(1)).save(any(Rating.class));
    }

    @Test
    @DisplayName("Should throw exception when user not found for rating")
    void testSubmitRatingUserNotFound() {
        RatingRequest ratingRequest = new RatingRequest();
        ratingRequest.setStoreId(1L);
        ratingRequest.setValue(5);

        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        assertNotNull(assertThrows(RuntimeException.class, () -> storeService.submitRating(999L, ratingRequest)));
    }

    @Test
    @DisplayName("Should throw exception when store not found for rating")
    void testSubmitRatingStoreNotFound() {
        RatingRequest ratingRequest = new RatingRequest();
        ratingRequest.setStoreId(999L);
        ratingRequest.setValue(5);

        when(userRepository.findById(2L)).thenReturn(Optional.of(testUser));
        when(storeRepository.findById(999L)).thenReturn(Optional.empty());

        assertNotNull(assertThrows(RuntimeException.class, () -> storeService.submitRating(2L, ratingRequest)));
    }

    @Test
    @DisplayName("Should convert store to response")
    void testToStoreResponse() {
        when(ratingRepository.findAverageRatingByStore(testStore)).thenReturn(4.5);
        when(userRepository.findById(2L)).thenReturn(Optional.of(testUser));
        when(ratingRepository.findByUserAndStore(testUser, testStore)).thenReturn(Optional.empty());

        StoreResponse response = storeService.toStoreResponse(testStore, 2L);

        assertNotNull(response);
        assertEquals("Test Store", response.getName());
        assertEquals("store@example.com", response.getEmail());
        assertEquals(4.5, response.getAverageRating());
    }
}
