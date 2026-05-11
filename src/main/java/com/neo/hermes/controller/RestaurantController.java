package com.neo.hermes.controller;

import com.neo.hermes.dto.request.RestaurantRequest;
import com.neo.hermes.dto.response.RestaurantResponse;
import com.neo.hermes.service.RestaurantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/restaurants")
@RequiredArgsConstructor
@Tag(name = "Restaurants", description = "Manage restaurant listings")
public class RestaurantController {

    private final RestaurantService restaurantService;

    @Operation(summary = "Add a new restaurant")
    @PostMapping
    public ResponseEntity<RestaurantResponse> create(@Valid @RequestBody RestaurantRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(restaurantService.create(req));
    }

    @Operation(summary = "Get all restaurants")
    @GetMapping
    public ResponseEntity<List<RestaurantResponse>> getAll() {
        return ResponseEntity.ok(restaurantService.findAll());
    }

    @Operation(summary = "Get a restaurant by ID")
    @GetMapping("/{id}")
    public ResponseEntity<RestaurantResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(restaurantService.findById(id));
    }

    @Operation(summary = "Find restaurants by cuisine type")
    @GetMapping("/cuisine/{cuisine}")
    public ResponseEntity<List<RestaurantResponse>> getByCuisine(@PathVariable String cuisine) {
        return ResponseEntity.ok(restaurantService.findByCuisine(cuisine));
    }

    @Operation(summary = "Get all open restaurants")
    @GetMapping("/open")
    public ResponseEntity<List<RestaurantResponse>> getOpenRestaurants() {
        return ResponseEntity.ok(restaurantService.findOpenRestaurants());
    }

    @Operation(summary = "Update restaurant details")
    @PutMapping("/{id}")
    public ResponseEntity<RestaurantResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody RestaurantRequest req) {
        return ResponseEntity.ok(restaurantService.update(id, req));
    }

    @Operation(summary = "Delete a restaurant")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        restaurantService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/rating/{rating}")
    public ResponseEntity<List<RestaurantResponse>> getTopRated(
            @PathVariable Integer rating) {
        return ResponseEntity.ok(restaurantService.findTopRated(rating));
    }
}