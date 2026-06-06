package com.storerating.repository;

import com.storerating.entity.Rating;
import com.storerating.entity.Store;
import com.storerating.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    Optional<Rating> findByUserAndStore(User user, Store store);
    List<Rating> findByStore(Store store);

    @Query("SELECT AVG(r.value) FROM Rating r WHERE r.store = :store")
    Double findAverageRatingByStore(@Param("store") Store store);
}
