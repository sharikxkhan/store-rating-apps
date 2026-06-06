package com.storerating.service;

import com.storerating.dto.*;
import com.storerating.entity.Store;
import com.storerating.entity.User;
import com.storerating.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final RatingRepository ratingRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(UserRepository userRepository, StoreRepository storeRepository,
                       RatingRepository ratingRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.storeRepository = storeRepository;
        this.ratingRepository = ratingRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AdminDashboardResponse getDashboard() {
        return AdminDashboardResponse.builder()
                .totalUsers(userRepository.count())
                .totalStores(storeRepository.count())
                .totalRatings(ratingRepository.count())
                .build();
    }

    public UserResponse createUser(CreateUserRequest req) {
        if (userRepository.existsByEmail(req.getEmail()))
            throw new RuntimeException("Email already exists");
        User user = User.builder()
                .name(req.getName()).email(req.getEmail())
                .address(req.getAddress())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(req.getRole()).build();
        user = java.util.Objects.requireNonNull(userRepository.save(user), "User save failed");
        return toUserResponse(user);
    }

    public StoreResponse createStore(CreateStoreRequest req) {
        if (storeRepository.existsByEmail(req.getEmail()))
            throw new RuntimeException("Store email already exists");
        Store store = Store.builder()
                .name(req.getName()).email(req.getEmail())
                .address(req.getAddress()).build();
        if (req.getOwnerId() != null) {
            User owner = userRepository.findById(req.getOwnerId())
                    .orElseThrow(() -> new RuntimeException("Owner not found"));
            if (owner.getRole() != User.Role.STORE_OWNER)
                throw new RuntimeException("User is not a Store Owner");
            store.setOwner(owner);
        }
        store = java.util.Objects.requireNonNull(storeRepository.save(store), "Store save failed");
        return toStoreResponse(store, null);
    }

    public List<UserResponse> getUsers(String name, String email, String address, String role) {
        User.Role roleEnum = null;
        if (role != null && !role.isBlank()) {
            try { roleEnum = User.Role.valueOf(role.toUpperCase()); } catch (Exception ignored) {}
        }
        return userRepository.findWithFilters(
                blankToNull(name), blankToNull(email), blankToNull(address), roleEnum
        ).stream().map(this::toUserResponse).collect(Collectors.toList());
    }

    public List<StoreResponse> getStores(String name, String address) {
        return storeRepository.findWithFilters(blankToNull(name), blankToNull(address))
                .stream().map(s -> toStoreResponse(s, null)).collect(Collectors.toList());
    }

    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return toUserResponse(user);
    }

    public UserResponse toUserResponse(User user) {
        Double rating = null;
        if (user.getRole() == User.Role.STORE_OWNER) {
            Optional<Store> storeOpt = storeRepository.findByOwner(user);
            if (storeOpt.isPresent()) {
                rating = ratingRepository.findAverageRatingByStore(storeOpt.get());
            }
        }
        return UserResponse.builder()
                .id(user.getId()).name(user.getName())
                .email(user.getEmail()).address(user.getAddress())
                .role(user.getRole()).storeRating(rating).build();
    }

    public StoreResponse toStoreResponse(Store store, Long currentUserId) {
        Double avg = ratingRepository.findAverageRatingByStore(store);
        Integer userRating = null;
        if (currentUserId != null) {
            Optional<User> userOpt = userRepository.findById(currentUserId);
            if (userOpt.isPresent()) {
                userRating = ratingRepository.findByUserAndStore(userOpt.get(), store)
                        .map(r -> r.getValue()).orElse(null);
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
