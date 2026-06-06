package com.storerating.service;

import com.storerating.dto.*;
import com.storerating.entity.*;
import com.storerating.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StoreService {

    private final StoreRepository storeRepository;
    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;

    public StoreService(StoreRepository storeRepository, RatingRepository ratingRepository, UserRepository userRepository) {
        this.storeRepository = storeRepository;
        this.ratingRepository = ratingRepository;
        this.userRepository = userRepository;
    }

    public List<StoreResponse> getStores(String name, String address, Long currentUserId) {
        List<Store> stores = storeRepository.findWithFilters(blankToNull(name), blankToNull(address));
        return stores.stream().map(s -> toStoreResponse(s, currentUserId)).toList();
    }

    public RatingResponse submitRating(Long userId, RatingRequest req) {
        User user = userRepository.findById(java.util.Objects.requireNonNull(userId, "userId cannot be null"))
                .orElseThrow(() -> new RuntimeException("User not found"));
        Store store = storeRepository.findById(java.util.Objects.requireNonNull(req.getStoreId(), "storeId cannot be null"))
                .orElseThrow(() -> new RuntimeException("Store not found"));
        Rating rating = ratingRepository.findByUserAndStore(user, store)
                .orElse(Rating.builder().user(user).store(store).build());
        rating.setValue(req.getValue());
        rating = ratingRepository.save(rating);
        return RatingResponse.builder()
                .id(rating.getId()).value(rating.getValue())
                .storeId(rating.getStore().getId())
                .storeName(rating.getStore().getName())
                .userId(rating.getUser().getId())
                .userName(rating.getUser().getName())
                .userEmail(rating.getUser().getEmail())
                .build();
    }

    public StoreResponse toStoreResponse(Store store, Long currentUserId) {
        Double avg = ratingRepository.findAverageRatingByStore(store);
        Integer userRating = null;
        if (currentUserId != null) {
            Optional<User> userOpt = userRepository.findById(currentUserId);
            if (userOpt.isPresent()) {
                userRating = ratingRepository.findByUserAndStore(userOpt.get(), store)
                        .map(Rating::getValue).orElse(null);
            }
        }
        return StoreResponse.builder()
                .id(store.getId()).name(store.getName())
                .email(store.getEmail()).address(store.getAddress())
                .averageRating(avg).userRating(userRating)
                .ownerId(store.getOwner() != null ? store.getOwner().getId() : null)
                .ownerName(store.getOwner() != null ? store.getOwner().getName() : null)
                .build();
    }

    private String blankToNull(String s) {
        return (s == null || s.isBlank()) ? null : s;
    }
}
