package com.neo.hermes.service;

import com.neo.hermes.dto.request.RestaurantRequest;
import com.neo.hermes.dto.response.RestaurantResponse;
import com.neo.hermes.entity.Restaurant;
import com.neo.hermes.exception.ResourceNotFoundException;
import com.neo.hermes.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public List<RestaurantResponse> findTopRated(Integer rating) {
        return restaurantRepository.findByRatingGreaterThanEqual(rating)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public RestaurantResponse create(RestaurantRequest req) {
        Restaurant restaurant = Restaurant.builder()
                .name(req.getName())
                .address(req.getAddress())
                .phone(req.getPhone())
                .cuisine(req.getCuisine())
                .rating(req.getRating())
                .isOpen(req.getIsOpen())
                .build();
        return toResponse(restaurantRepository.save(restaurant));
    }

    public List<RestaurantResponse> findAll() {
        return restaurantRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public RestaurantResponse findById(Long id) {
        return toResponse(getRestaurantOrThrow(id));
    }

    public List<RestaurantResponse> findByCuisine(String cuisine) {
        return restaurantRepository.findByCuisine(cuisine).stream()
                .map(this::toResponse)
                .toList();
    }

    public List<RestaurantResponse> findOpenRestaurants() {
        return restaurantRepository.findByIsOpenTrue().stream()
                .map(this::toResponse)
                .toList();
    }

    public RestaurantResponse update(Long id, RestaurantRequest req) {
        Restaurant restaurant = getRestaurantOrThrow(id);
        restaurant.setName(req.getName());
        restaurant.setAddress(req.getAddress());
        restaurant.setPhone(req.getPhone());
        restaurant.setCuisine(req.getCuisine());
        restaurant.setRating(req.getRating());
        restaurant.setIsOpen(req.getIsOpen());
        return toResponse(restaurantRepository.save(restaurant));
    }

    public void delete(Long id) {
        getRestaurantOrThrow(id);
        restaurantRepository.deleteById(id);
    }

    public Restaurant getRestaurantOrThrow(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Restaurant not found with id: " + id));
    }

    private RestaurantResponse toResponse(Restaurant r) {
        return RestaurantResponse.builder()
                .id(r.getId())
                .name(r.getName())
                .address(r.getAddress())
                .phone(r.getPhone())
                .cuisine(r.getCuisine())
                .rating(r.getRating())
                .isOpen(r.getIsOpen())
                .totalOrders(r.getOrders().size())
                .build();
    }
}