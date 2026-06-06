package com.storerating.service;

import com.storerating.dto.RatingResponse;
import com.storerating.entity.*;
import com.storerating.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StoreOwnerService {

    @Autowired private StoreRepository storeRepository;
    @Autowired private RatingRepository ratingRepository;
    @Autowired private UserRepository userRepository;

    public Map<String, Object> getDashboard(String ownerEmail) {
        User owner = userRepository.findByEmail(ownerEmail)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
        Store store = storeRepository.findByOwner(owner)
                .orElseThrow(() -> new RuntimeException("No store found for this owner"));

        Double avg = ratingRepository.findAverageRatingByStore(store);
        List<Rating> ratings = ratingRepository.findByStore(store);

        List<RatingResponse> ratingResponses = ratings.stream().map(r -> {
            RatingResponse resp = new RatingResponse();
            resp.setId(r.getId());
            resp.setValue(r.getValue());
            resp.setStoreId(store.getId());
            resp.setStoreName(store.getName());
            resp.setUserId(r.getUser().getId());
            resp.setUserName(r.getUser().getName());
            resp.setUserEmail(r.getUser().getEmail());
            return resp;
        }).collect(Collectors.toList());

        Map<String, Object> result = new HashMap<>();
        result.put("averageRating", avg != null ? avg : 0.0);
        result.put("totalRatings", ratings.size());
        result.put("storeName", store.getName());
        result.put("storeAddress", store.getAddress());
        result.put("userRatings", ratingResponses);
        return result;
    }
}
