package com.example.foodordering.Controller;

import com.example.foodordering.ApiResponse.ApiResponse;
import com.example.foodordering.Model.Meal;
import com.example.foodordering.Service.MealService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/meal")
@RequiredArgsConstructor
public class MealController {

    private final MealService mealService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMeals() {
        return ResponseEntity.ok(mealService.getAllMeals());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMeal(@RequestBody @Valid Meal meal, Errors errors) {
        if (errors.hasErrors()) {
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        mealService.addMeal(meal);
        return ResponseEntity.status(200).body(new ApiResponse("Meal added"));
    }

    @PutMapping("/update/{mealId}")
    public ResponseEntity<?> updateMeal(@PathVariable String mealId, @RequestBody @Valid Meal meal, Errors errors) {
        if (errors.hasErrors()) {
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = mealService.updateMeal(mealId, meal);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Meal updated"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Meal not found"));
    }

    @DeleteMapping("/delete/{mealId}")
    public ResponseEntity<?> deleteMeal(@PathVariable String mealId) {
        boolean isDeleted = mealService.deleteMeal(mealId);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Meal deleted"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Meal not found"));
    }


    @GetMapping("/byRestaurant/{restaurantId}")
    public ResponseEntity<?> getMealsByRestaurant(@PathVariable String restaurantId) {
        return ResponseEntity.status(200).body(mealService.getMealsByRestaurant(restaurantId));
    }


    @PutMapping("/unavailable/{name}")
    public ResponseEntity<?> markUnavailable(@PathVariable String name) {
        boolean updated = mealService.markUnavailable(name);
        if (updated) {
            return ResponseEntity.status(200).body(new ApiResponse("Meal marked as unavailable"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Meal not found"));
    }

    @PutMapping("/addAllergy/{mealId}")
    public ResponseEntity<?> addAllergicIngredient(@PathVariable String mealId, @RequestBody String ingredient) {

        boolean updated = mealService.addAllergicIngredient(mealId, ingredient);

        if (!updated) {
            return ResponseEntity.status(404).body(new ApiResponse("Meal not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Allergic ingredient added"));
    }

    @GetMapping("/allergies/{mealId}")
    public ResponseEntity<?> getAllergicIngredients(@PathVariable String mealId) {

        ArrayList<String> allergies = mealService.getAllergicIngredients(mealId);

        if (allergies == null) {
            return ResponseEntity.status(404).body(new ApiResponse("Meal not found"));
        }

        if (allergies.isEmpty()) {
            return ResponseEntity.status(200).body(new ApiResponse("This meal has no allergic ingredients"));
        }

        return ResponseEntity.status(200).body(allergies);
    }


}
