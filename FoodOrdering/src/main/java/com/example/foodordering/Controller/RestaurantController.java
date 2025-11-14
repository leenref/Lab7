package com.example.foodordering.Controller;

import com.example.foodordering.ApiResponse.ApiResponse;
import com.example.foodordering.Model.Restaurant;
import com.example.foodordering.Service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/restaurant")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllRestaurants() {
        return ResponseEntity.ok(restaurantService.getAllRestaurants());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addRestaurant(@RequestBody @Valid Restaurant restaurant, Errors errors) {
        if (errors.hasErrors()) {
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        restaurantService.addRestaurant(restaurant);
        return ResponseEntity.status(200).body(new ApiResponse("Restaurant added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateRestaurant(@PathVariable String id, @RequestBody @Valid Restaurant restaurant, Errors errors) {
        if (errors.hasErrors()) {
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = restaurantService.updateRestaurant(id, restaurant);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Restaurant updated"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Restaurant not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteRestaurant(@PathVariable String id) {
        boolean isDeleted = restaurantService.deleteRestaurant(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Restaurant deleted"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Restaurant not found"));
    }


    @GetMapping("/filter/{rating}")
    public ResponseEntity<?> filterByRating(@PathVariable double rating) {
        return ResponseEntity.status(200).body(restaurantService.filterByRating(rating));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<?> getRestaurantsByCategory(@PathVariable String category) {

        ArrayList<Restaurant> result = restaurantService.getRestaurantsByCategory(category);

        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No restaurants found for category: " + category));
        }

        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/sort/rating")
    public ResponseEntity<?> sortRestaurantsByRating() {

        ArrayList<Restaurant> result = restaurantService.sortByRating();

        if (result.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No restaurants available"));
        }

        return ResponseEntity.status(200).body(result);
    }


}
