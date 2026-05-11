package com.neo.hermes.repository;

import com.neo.hermes.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    List<Restaurant> findByCuisine(String cuisine);
    List<Restaurant> findByIsOpenTrue();
    List<Restaurant> findByRatingGreaterThanEqual(Integer rating);
}